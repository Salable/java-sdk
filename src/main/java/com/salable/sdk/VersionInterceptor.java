package com.salable.sdk;

import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/**
 * Sends the API version on every request from this client.
 *
 * <p>Registered after the retry interceptor, so each attempt sends the same header.
 */
final class VersionInterceptor implements Interceptor {
  private final String version;

  VersionInterceptor(String version) {
    this.version = version;
  }

  @Override
  public Response intercept(Chain chain) throws IOException {
    Request request = chain.request().newBuilder().header("version", version).build();
    return chain.proceed(request);
  }
}
