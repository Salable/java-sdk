package com.salable.sdk.client.api.subscriptionplanlineitems;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import com.salable.sdk.client.api.subscriptionplanlineitems.item.SubscriptionPlanLineItemsItemRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /api/subscription-plan-line-items
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SubscriptionPlanLineItemsRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the com.salable.sdk.client.api.subscriptionPlanLineItems.item collection
     * @param id Resource ID
     * @return a {@link SubscriptionPlanLineItemsItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SubscriptionPlanLineItemsItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new SubscriptionPlanLineItemsItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link SubscriptionPlanLineItemsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public SubscriptionPlanLineItemsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/api/subscription-plan-line-items", pathParameters);
    }
    /**
     * Instantiates a new {@link SubscriptionPlanLineItemsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public SubscriptionPlanLineItemsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/api/subscription-plan-line-items", rawUrl);
    }
}
