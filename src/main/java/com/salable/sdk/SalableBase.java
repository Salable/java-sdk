package com.salable.sdk;

import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.http.KiotaClientFactory;
import com.microsoft.kiota.http.OkHttpRequestAdapter;
import com.microsoft.kiota.http.middleware.options.RetryHandlerOption;
import com.microsoft.kiota.http.middleware.options.UserAgentHandlerOption;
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
 * What every API version's client shares: authentication, the default HTTP stack, and the {@code
 * version} header.
 *
 * <p>The clients themselves are generated from versions.json: {@code Salable} for v1 and {@code
 * SalableV2}, {@code SalableV3}, and so on for later versions. Each one carries its version's
 * request builders and models on {@code api} and sends the same version on every request, so the
 * two cannot disagree.
 *
 * <p>The default client calls {@code https://salable.app}, times out after 30 seconds, retries 429,
 * 503, and 504, and sends a {@code salable-java/<version>} User-Agent.
 *
 * <p>A client passed to {@link AbstractBuilder#httpClient} replaces the default timeout, retries,
 * and User-Agent. Set those on that client if you still want them. It still sends the version
 * header, and that client is not modified.
 */
public abstract class SalableBase {
  /** Production Salable API origin. */
  public static final String DEFAULT_BASE_URL = "https://salable.app";

  /** Applied when the caller does not pass a custom HTTP client. */
  public static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(30);

  private static final String PRODUCT_NAME = "salable-java";

  /** API version this client was built for. Sent on the {@code version} header. */
  public final String apiVersion;

  /** Adapter the generated client for this version sends through. */
  final OkHttpRequestAdapter adapter;

  private final OkHttpClient httpClient;

  SalableBase(AbstractBuilder<?, ?> builder, String apiVersion) {
    if (builder.apiKey == null || builder.apiKey.isBlank()) {
      throw new IllegalArgumentException("salable: api key is required");
    }
    if (builder.httpClient != null && builder.clientCustomizer != null) {
      throw new IllegalArgumentException(
          "salable: pass either an HTTP client or a handler, not both");
    }

    this.apiVersion = apiVersion;
    String origin = validateBaseUrl(builder.baseUrl == null ? DEFAULT_BASE_URL : builder.baseUrl);
    this.httpClient =
        builder.httpClient != null
            ? clientSendingVersion(builder.httpClient, this.apiVersion)
            : defaultHttpClient(builder.clientCustomizer, this.apiVersion);

    ApiKeyAuthentication authentication =
        new ApiKeyAuthentication(builder.apiKey, allowedHosts(origin));
    this.adapter =
        new OkHttpRequestAdapter(
            authentication, new JsonFallbackParseNodeFactory(), null, this.httpClient);
    this.adapter.setBaseUrl(origin);
  }

  /** Package version from the jar manifest, or {@code 0.0.0} for a local checkout. */
  public static String version() {
    Package pkg = SalableBase.class.getPackage();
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

  private static OkHttpClient defaultHttpClient(
      @Nullable Consumer<OkHttpClient.Builder> customizer, String version) {
    UserAgentHandlerOption userAgent = new UserAgentHandlerOption();
    userAgent.setProductName(PRODUCT_NAME);
    userAgent.setProductVersion(version());

    RetryHandlerOption retry = new RetryHandlerOption(SalableBase::shouldRetry, 3, 2);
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

  /**
   * Options every version's builder shares.
   *
   * @param <C> client this builder returns
   * @param <B> the concrete builder, so calls chain
   */
  public abstract static class AbstractBuilder<
      C extends SalableBase, B extends AbstractBuilder<C, B>> {
    private final String apiKey;
    private String baseUrl;
    private OkHttpClient httpClient;
    private Consumer<OkHttpClient.Builder> clientCustomizer;

    AbstractBuilder(String apiKey) {
      this.apiKey = apiKey;
    }

    abstract B self();

    /** Sets the API origin. The default is {@link SalableBase#DEFAULT_BASE_URL}. */
    public B baseUrl(String baseUrl) {
      this.baseUrl = baseUrl;
      return self();
    }

    /**
     * Uses the provided client for every request.
     *
     * <p>A custom client replaces the default timeout, retry handler, and User-Agent. Set those on
     * the client you pass in when you need them. The version header is still sent, and this client
     * is not modified.
     */
    public B httpClient(OkHttpClient httpClient) {
      if (httpClient == null) {
        throw new IllegalArgumentException("salable: http client is null");
      }
      this.httpClient = httpClient;
      return self();
    }

    /**
     * Adjusts the default client before it is built. Tests use this. Do not combine it with {@link
     * #httpClient}.
     */
    B clientCustomizer(Consumer<OkHttpClient.Builder> clientCustomizer) {
      this.clientCustomizer = clientCustomizer;
      return self();
    }

    /** Builds the client. */
    public abstract C build();
  }
}
