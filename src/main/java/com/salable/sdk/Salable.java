package com.salable.sdk;

import com.microsoft.kiota.authentication.ApiKeyAuthenticationProvider;
import com.microsoft.kiota.authentication.KeyLocation;
import com.microsoft.kiota.http.OkHttpRequestAdapter;
import com.salable.sdk.client.SalableClient;

public class Salable {
    public final SalableClient.ApiRequestBuilder api;

    public Salable(String apiKey) {
        var authProvider = new ApiKeyAuthenticationProvider(
            "Bearer " + apiKey,
            "Authorization",
            KeyLocation.Header
        );
        var adapter = new OkHttpRequestAdapter(authProvider);
        var client = new SalableClient(adapter);
        this.api = client.getApi();
    }
}
