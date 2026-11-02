package com.salable.sdk.client.api.stripe;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import com.salable.sdk.client.api.stripe.accountsession.AccountSessionRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /api/stripe
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class StripeRequestBuilder extends BaseRequestBuilder {
    /**
     * The accountSession property
     * @return a {@link AccountSessionRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AccountSessionRequestBuilder accountSession() {
        return new AccountSessionRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link StripeRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public StripeRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/api/stripe", pathParameters);
    }
    /**
     * Instantiates a new {@link StripeRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public StripeRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/api/stripe", rawUrl);
    }
}
