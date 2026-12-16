package com.salable.sdk;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.salable.sdk.client.models.CreateProductRequestSchema;
import com.salable.sdk.client.models.CreateProductResponseSchema;
import com.salable.sdk.client.models.ErrorResponseBody;
import com.salable.sdk.client.models.GetProductListSchema;
import java.time.Duration;
import java.util.List;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import okhttp3.mockwebserver.RecordedRequest;
import org.junit.jupiter.api.Test;

class SalableTest {
  @Test
  void rejectsEmptyApiKey() {
    for (String apiKey : new String[] {"", "   "}) {
      IllegalArgumentException exception =
          assertThrows(IllegalArgumentException.class, () -> new Salable(apiKey));
      assertTrue(exception.getMessage().contains("api key is required"));
    }
  }

  @Test
  void rejectsInvalidBaseUrl() {
    for (String baseUrl : new String[] {"not a url", "ftp://example.com"}) {
      IllegalArgumentException exception =
          assertThrows(
              IllegalArgumentException.class,
              () -> Salable.builder("key").baseUrl(baseUrl).build());
      assertTrue(exception.getMessage().contains("invalid base URL"));
    }
  }

  @Test
  void rejectsNullHttpClient() {
    IllegalArgumentException exception =
        assertThrows(IllegalArgumentException.class, () -> Salable.builder("key").httpClient(null));
    assertTrue(exception.getMessage().contains("http client is null"));
  }

  @Test
  void rejectsHandlerAndHttpClientTogether() {
    IllegalArgumentException exception =
        assertThrows(
            IllegalArgumentException.class,
            () ->
                Salable.builder("key")
                    .httpClient(new OkHttpClient())
                    .clientCustomizer(builder -> {})
                    .build());
    assertTrue(exception.getMessage().contains("not both"));
  }

  @Test
  void defaultClientHasTimeout() {
    Salable salable = new Salable("key");
    assertEquals(Salable.DEFAULT_TIMEOUT.toMillis(), salable.httpClient().callTimeoutMillis());
  }

  @Test
  void customHttpClientReplacesDefaultStack() {
    OkHttpClient custom = new OkHttpClient.Builder().callTimeout(Duration.ofSeconds(5)).build();
    List<Interceptor> interceptors = custom.interceptors();
    Salable salable = Salable.builder("key").httpClient(custom).build();

    assertSame(interceptors, custom.interceptors());
    assertNotSame(custom, salable.httpClient());
    assertEquals(Duration.ofSeconds(5).toMillis(), salable.httpClient().callTimeoutMillis());
    assertTrue(
        salable.httpClient().interceptors().stream()
            .anyMatch(VersionInterceptor.class::isInstance));
  }

  @Test
  void rejectsEmptyApiVersion() {
    IllegalArgumentException exception =
        assertThrows(
            IllegalArgumentException.class, () -> Salable.builder("key").version("  ").build());
    assertTrue(exception.getMessage().contains("api version is empty"));
  }

  @Test
  void defaultClientSendsPinnedVersion() throws Exception {
    try (MockWebServer server = new MockWebServer()) {
      server.enqueue(jsonResponse("{\"data\":[],\"hasMore\":false}"));
      server.start();
      Salable salable = Salable.builder("secret-key").baseUrl(server.url("/").toString()).build();

      salable.api.products().get();

      RecordedRequest request = server.takeRequest();
      assertEquals(Salable.PINNED_API_VERSION, salable.apiVersion);
      assertEquals(Salable.PINNED_API_VERSION, request.getHeader("version"));
      assertEquals("Bearer secret-key", request.getHeader("Authorization"));
    }
  }

  @Test
  void versionSendsChosenString() throws Exception {
    try (MockWebServer server = new MockWebServer()) {
      server.enqueue(jsonResponse("{\"data\":[],\"hasMore\":false}"));
      server.start();
      Salable salable =
          Salable.builder("secret-key").version("v2").baseUrl(server.url("/").toString()).build();

      salable.api.products().get();

      RecordedRequest request = server.takeRequest();
      assertEquals("v2", salable.apiVersion);
      assertEquals("v2", request.getHeader("version"));
      assertEquals("Bearer secret-key", request.getHeader("Authorization"));
    }
  }

  @Test
  void twoClientsSendTheirOwnVersions() throws Exception {
    try (MockWebServer firstServer = new MockWebServer();
        MockWebServer secondServer = new MockWebServer()) {
      firstServer.enqueue(jsonResponse("{\"data\":[],\"hasMore\":false}"));
      secondServer.enqueue(jsonResponse("{\"data\":[],\"hasMore\":false}"));
      firstServer.start();
      secondServer.start();
      Salable first = Salable.builder("first-key").baseUrl(firstServer.url("/").toString()).build();
      Salable second =
          Salable.builder("second-key")
              .version("v2")
              .baseUrl(secondServer.url("/").toString())
              .build();

      first.api.products().get();
      second.api.products().get();

      RecordedRequest firstRequest = firstServer.takeRequest();
      RecordedRequest secondRequest = secondServer.takeRequest();
      assertEquals("v1", firstRequest.getHeader("version"));
      assertEquals("Bearer first-key", firstRequest.getHeader("Authorization"));
      assertEquals("v2", secondRequest.getHeader("version"));
      assertEquals("Bearer second-key", secondRequest.getHeader("Authorization"));
    }
  }

  @Test
  void customHttpClientSendsVersionHeader() throws Exception {
    try (MockWebServer server = new MockWebServer()) {
      server.enqueue(jsonResponse("{\"data\":[],\"hasMore\":false}"));
      server.start();
      OkHttpClient custom = new OkHttpClient();
      List<Interceptor> interceptors = custom.interceptors();
      Salable salable =
          Salable.builder("secret-key")
              .version("v2")
              .baseUrl(server.url("/").toString())
              .httpClient(custom)
              .build();

      salable.api.products().get();

      RecordedRequest request = server.takeRequest();
      assertSame(interceptors, custom.interceptors());
      assertEquals("v2", request.getHeader("version"));
      assertEquals("Bearer secret-key", request.getHeader("Authorization"));
    }
  }

  @Test
  void versionFallsBackForDevCheckout() {
    assertEquals("0.0.0", Salable.version());
  }

  @Test
  void productsListSendsBearerTokenUserAgentAndQuery() throws Exception {
    try (MockWebServer server = new MockWebServer()) {
      server.enqueue(
          new MockResponse()
              .setHeader("Content-Type", "application/json")
              .setBody(
                  "{\"data\":[],\"hasMore\":false,\"nextCursor\":\"cursor-1\",\"previousCursor\":null}"));
      server.start();
      Salable salable = Salable.builder("secret-key").baseUrl(server.url("/").toString()).build();

      GetProductListSchema products =
          salable
              .api
              .products()
              .get(
                  config -> {
                    config.queryParameters.limit = 20;
                    config.queryParameters.after = "cursor-from-previous-page";
                  });

      assertNotNull(products);
      assertEquals("cursor-1", products.getNextCursor());

      RecordedRequest request = server.takeRequest();
      assertEquals("Bearer secret-key", request.getHeader("Authorization"));
      assertNotNull(request.getHeader("User-Agent"));
      assertTrue(request.getHeader("User-Agent").contains("salable-java/"));
      String path = request.getPath();
      assertNotNull(path);
      assertTrue(path.startsWith("/api/products?"));
      assertTrue(path.contains("limit=20"));
      assertTrue(path.contains("after=cursor-from-previous-page"));
    }
  }

  @Test
  void customBaseUrlReceivesBearerToken() throws Exception {
    try (MockWebServer server = new MockWebServer()) {
      server.enqueue(
          new MockResponse()
              .setHeader("Content-Type", "application/json")
              .setBody("{\"data\":[],\"hasMore\":false}"));
      server.start();
      String origin = server.url("/").toString();
      Salable salable = Salable.builder("secret-key").baseUrl(origin).build();

      salable.api.products().get();

      RecordedRequest request = server.takeRequest();
      assertEquals("Bearer secret-key", request.getHeader("Authorization"));
      String path = request.getPath();
      assertNotNull(path);
      assertTrue(path.startsWith("/api/products"));
      assertTrue(request.getRequestUrl().toString().startsWith(origin.replaceAll("/$", "")));
    }
  }

  @Test
  void productsCreateSendsJsonBody() throws Exception {
    try (MockWebServer server = new MockWebServer()) {
      server.enqueue(
          new MockResponse()
              .setResponseCode(201)
              .setHeader("Content-Type", "application/json")
              .setBody(
                  "{\"data\":{\"id\":\"prod_123\",\"name\":\"Demo Product\",\"isActive\":true}}"));
      server.start();
      Salable salable = Salable.builder("secret-key").baseUrl(server.url("/").toString()).build();

      CreateProductRequestSchema body = new CreateProductRequestSchema();
      body.setName("Demo Product");
      body.setIsActive(true);
      CreateProductResponseSchema created = salable.api.products().post(body);

      assertNotNull(created);
      assertNotNull(created.getData());
      assertEquals("prod_123", created.getData().getId());

      RecordedRequest request = server.takeRequest();
      assertNotNull(request.getHeader("Content-Type"));
      assertTrue(request.getHeader("Content-Type").startsWith("application/json"));
      assertNull(request.getHeader("Content-Encoding"));
      String payload = request.getBody().readUtf8();
      assertTrue(payload.startsWith("{"));
      assertTrue(
          payload.contains("\"name\":\"Demo Product\"")
              || payload.contains("\"name\": \"Demo Product\""));
      assertTrue(payload.contains("\"isActive\":true") || payload.contains("\"isActive\": true"));
    }
  }

  @Test
  void productsCreateReadsJsonLabeledTextPlain() throws Exception {
    try (MockWebServer server = new MockWebServer()) {
      server.enqueue(
          new MockResponse()
              .setResponseCode(201)
              .setHeader("Content-Type", "text/plain; charset=utf-8")
              .setBody(
                  "{\"data\":{\"id\":\"prod_text\",\"name\":\"Demo Product\",\"isActive\":true}}"));
      server.start();
      Salable salable = Salable.builder("secret-key").baseUrl(server.url("/").toString()).build();

      CreateProductRequestSchema body = new CreateProductRequestSchema();
      body.setName("Demo Product");
      body.setIsActive(true);
      CreateProductResponseSchema created = salable.api.products().post(body);

      assertNotNull(created);
      assertNotNull(created.getData());
      assertEquals("prod_text", created.getData().getId());
    }
  }

  @Test
  void apiErrorIsErrorResponseBody() throws Exception {
    try (MockWebServer server = new MockWebServer()) {
      server.enqueue(
          new MockResponse()
              .setResponseCode(404)
              .setHeader("Content-Type", "application/json")
              .setBody("{\"title\":\"Not found\",\"detail\":\"missing product\"}"));
      server.start();
      Salable salable = Salable.builder("secret-key").baseUrl(server.url("/").toString()).build();

      ErrorResponseBody error =
          assertThrows(ErrorResponseBody.class, () -> salable.api.products().byId("missing").get());
      assertEquals(404, error.getResponseStatusCode());
      assertEquals("Not found", error.getTitle());
      assertEquals("missing product", error.getDetail());
    }
  }

  @Test
  void shouldRetry() {
    assertTrue(Salable.shouldRetry(0, 0, null, null));
    for (int status : new int[] {429, 503, 504}) {
      assertTrue(Salable.shouldRetry(0, 0, null, response(status)), "status " + status);
    }
    for (int status : new int[] {200, 201, 400, 404}) {
      assertFalse(Salable.shouldRetry(0, 0, null, response(status)), "status " + status);
    }
  }

  private static MockResponse jsonResponse(String body) {
    return new MockResponse().setHeader("Content-Type", "application/json").setBody(body);
  }

  private static okhttp3.Response response(int status) {
    Request request = new Request.Builder().url("https://salable.app/api/products").build();
    return new okhttp3.Response.Builder()
        .request(request)
        .protocol(Protocol.HTTP_1_1)
        .code(status)
        .message("status")
        .build();
  }
}
