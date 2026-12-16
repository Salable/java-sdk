package com.salable.sdk.client.api.paymentintegrations.item;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import com.salable.sdk.client.api.paymentintegrations.item.onboarding.OnboardingRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /api/payment-integrations/{id}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PaymentIntegrationsItemRequestBuilder extends BaseRequestBuilder {
    /**
     * The onboarding property
     * @return a {@link OnboardingRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public OnboardingRequestBuilder onboarding() {
        return new OnboardingRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link PaymentIntegrationsItemRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PaymentIntegrationsItemRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/api/payment-integrations/{id}", pathParameters);
    }
    /**
     * Instantiates a new {@link PaymentIntegrationsItemRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public PaymentIntegrationsItemRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/api/payment-integrations/{id}", rawUrl);
    }
}
