package com.salable.sdk;

import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.authentication.AllowedHostsValidator;
import com.microsoft.kiota.authentication.AuthenticationProvider;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Map;

/** Sends the API key as a bearer token when the request host is allowed. */
final class ApiKeyAuthentication implements AuthenticationProvider {
  private final String apiKey;
  private final AllowedHostsValidator allowedHosts;

  ApiKeyAuthentication(String apiKey, String... allowedHosts) {
    this.apiKey = apiKey;
    this.allowedHosts = new AllowedHostsValidator(allowedHosts);
  }

  @Override
  public void authenticateRequest(
      @Nonnull RequestInformation request,
      @Nullable Map<String, Object> additionalAuthenticationContext) {
    URI uri;
    try {
      uri = request.getUri();
    } catch (URISyntaxException exception) {
      throw new IllegalArgumentException("salable: invalid request URI", exception);
    }
    if (uri == null || !allowedHosts.isUrlHostValid(uri)) {
      return;
    }
    request.headers.add("Authorization", "Bearer " + apiKey);
  }
}
