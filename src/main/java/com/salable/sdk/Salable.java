package com.salable.sdk;

import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.http.KiotaClientFactory;
import com.microsoft.kiota.http.OkHttpRequestAdapter;
import com.microsoft.kiota.http.middleware.options.RetryHandlerOption;
import com.microsoft.kiota.http.middleware.options.UserAgentHandlerOption;
import com.salable.sdk.client.api.ApiRequestBuilder;
import jakarta.annotation.Nullable;
import java.net.URI;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/**
 * Official Java client for the Salable API.
 *
 * <p>Resource calls use the Kiota request builders on {@link #api}. Those methods are synchronous.
 * The default client calls {@code https://salable.app}, times out after 30 seconds, retries 429,
 * 503, and 504, and sends a {@code salable-java/<version>} User-Agent.
 *
 * <p>Every request sends the API version on the {@code version} header. The default is {@code v1}.
 * Pass {@link Builder#version} to send another version string.
 *
 * <p>A client passed to {@link Builder#httpClient} replaces the default timeout, retries, and
 * User-Agent. Set those on that client if you still want them. It still sends the version header,
 * and that client is not modified.
 */
public final class Salable {
  /** Production Salable API origin. */
  public static final String DEFAULT_BASE_URL = "https://salable.app";

  /** Applied when the caller does not pass a custom HTTP client. */
  public static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(30);

  /** API version sent when the caller does not choose one. Moving this pin is a new release. */
  public static final String PINNED_API_VERSION = "v1";

  private static final String PRODUCT_NAME = "salable-java";

  /** Root request builder for the Salable REST API. */
  public final ApiRequestBuilder api;

  /** Version string sent on the {@code version} header. */
  public final String apiVersion;

  private final OkHttpClient httpClient;

  /**
   * Returns a client that sends {@code apiKey} as a Bearer token.
   *
   * @param apiKey secret API key; blank values are rejected
   */
  public Salable(String apiKey) {
    this(builder(apiKey));
  }

  private Salable(Builder builder) {
    if (builder.apiKey == null || builder.apiKey.isBlank()) {
      throw new IllegalArgumentException("salable: api key is required");
    }
    if (builder.httpClient != null && builder.clientCustomizer != null) {
      throw new IllegalArgumentException(
          "salable: pass either an HTTP client or a handler, not both");
    }

    this.apiVersion = resolveApiVersion(builder.version);
    String origin = validateBaseUrl(builder.baseUrl == null ? DEFAULT_BASE_URL : builder.baseUrl);
    this.httpClient =
        builder.httpClient != null
            ? clientSendingVersion(builder.httpClient, this.apiVersion)
            : defaultHttpClient(builder.clientCustomizer, this.apiVersion);

    ApiKeyAuthentication authentication =
        new ApiKeyAuthentication(builder.apiKey, allowedHosts(origin));
    OkHttpRequestAdapter adapter =
        new OkHttpRequestAdapter(
            authentication, new JsonFallbackParseNodeFactory(), null, this.httpClient);
    adapter.setBaseUrl(origin);

    com.salable.sdk.client.Salable client = new com.salable.sdk.client.Salable(adapter);
    this.api = client.api();
  }

  /** Starts a client that sends {@code apiKey} as a Bearer token. */
  public static Builder builder(String apiKey) {
    return new Builder(apiKey);
  }

  /** Package version from the jar manifest, or {@code 0.0.0} for a local checkout. */
  public static String version() {
    Package pkg = Salable.class.getPackage();
    if (pkg == null) {
      return "0.0.0";
    }
    String installed = pkg.getImplementationVersion();
    if (installed == null || installed.isBlank() || installed.startsWith("dev-")) {
      return "0.0.0";
    }
    if (installed.startsWith("v")) {
      return installed.substring(1);
    }
    return installed;
  }

  /** The HTTP client used for every request. */
  OkHttpClient httpClient() {
    return httpClient;
  }

  /**
   * Allows another attempt only when the server never answered or asked the client to wait.
   * Successful writes and other client errors stay put.
   */
  static boolean shouldRetry(
      long delay, int executionCount, @Nullable Request request, @Nullable Response response) {
    if (response == null) {
      return true;
    }
    int status = response.code();
    return status == 429 || status == 503 || status == 504;
  }

  private static String resolveApiVersion(@Nullable String version) {
    if (version == null) {
      return PINNED_API_VERSION;
    }
    String chosen = version.trim();
    if (chosen.isEmpty()) {
      throw new IllegalArgumentException("salable: api version is empty");
    }
    return chosen;
  }

  private static OkHttpClient defaultHttpClient(
      @Nullable Consumer<OkHttpClient.Builder> customizer, String version) {
    UserAgentHandlerOption userAgent = new UserAgentHandlerOption();
    userAgent.setProductName(PRODUCT_NAME);
    userAgent.setProductVersion(version());

    RetryHandlerOption retry = new RetryHandlerOption(Salable::shouldRetry, 3, 2);
    OkHttpClient.Builder client =
        KiotaClientFactory.create(new RequestOption[] {userAgent, retry})
            .callTimeout(DEFAULT_TIMEOUT)
            .connectTimeout(DEFAULT_TIMEOUT)
            .readTimeout(DEFAULT_TIMEOUT)
            .writeTimeout(DEFAULT_TIMEOUT);
    if (customizer != null) {
      customizer.accept(client);
    }
    // After the retry interceptor, so each attempt sends the header again.
    client.addInterceptor(new VersionInterceptor(version));
    return client.build();
  }

  /** Returns a client that sends {@code version} without changing {@code client}. */
  private static OkHttpClient clientSendingVersion(OkHttpClient client, String version) {
    return client.newBuilder().addInterceptor(new VersionInterceptor(version)).build();
  }

  private static String validateBaseUrl(String baseUrl) {
    URI uri;
    try {
      uri = URI.create(baseUrl);
    } catch (IllegalArgumentException exception) {
      throw new IllegalArgumentException(
          "salable: invalid base URL \"" + baseUrl + "\"", exception);
    }
    String scheme = uri.getScheme();
    String host = uri.getHost();
    if (host == null || host.isEmpty() || (!"https".equals(scheme) && !"http".equals(scheme))) {
      throw new IllegalArgumentException("salable: invalid base URL \"" + baseUrl + "\"");
    }
    if (baseUrl.endsWith("/")) {
      return baseUrl.substring(0, baseUrl.length() - 1);
    }
    return baseUrl;
  }

  private static String[] allowedHosts(String baseUrl) {
    List<String> hosts = new ArrayList<>();
    hosts.add("salable.app");
    String host = URI.create(baseUrl).getHost();
    if (host != null && !host.isEmpty()) {
      String normalized = host.toLowerCase(Locale.ROOT);
      if (!hosts.contains(normalized)) {
        hosts.add(normalized);
      }
    }
    return hosts.toArray(String[]::new);
  }

  /** Configures a {@link Salable} client. */
  public static final class Builder {
    private final String apiKey;
    private String baseUrl;
    private String version;
    private OkHttpClient httpClient;
    private Consumer<OkHttpClient.Builder> clientCustomizer;

    private Builder(String apiKey) {
      this.apiKey = apiKey;
    }

    /** Sets the API origin. The default is {@link Salable#DEFAULT_BASE_URL}. */
    public Builder baseUrl(String baseUrl) {
      this.baseUrl = baseUrl;
      return this;
    }

    /**
     * Version string sent on the {@code version} header. The default is {@code v1}.
     *
     * @param version any non-empty version the server supports
     */
    public Builder version(String version) {
      this.version = version;
      return this;
    }

    /**
     * Uses the provided client for every request.
     *
     * <p>A custom client replaces the default timeout, retry handler, and User-Agent. Set those on
     * the client you pass in when you need them. The version header is still sent, and this client
     * is not modified.
     */
    public Builder httpClient(OkHttpClient httpClient) {
      if (httpClient == null) {
        throw new IllegalArgumentException("salable: http client is null");
      }
      this.httpClient = httpClient;
      return this;
    }

    /**
     * Adjusts the default client before it is built. Tests use this. Do not combine it with {@link
     * #httpClient}.
     */
    Builder clientCustomizer(Consumer<OkHttpClient.Builder> clientCustomizer) {
      this.clientCustomizer = clientCustomizer;
      return this;
    }

    public Salable build() {
      return new Salable(this);
    }
  }
}
