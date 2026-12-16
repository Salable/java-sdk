package com.salable.sdk.client.api;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.RequestAdapter;
import com.salable.sdk.client.api.ai.AiRequestBuilder;
import com.salable.sdk.client.api.apikeys.ApiKeysRequestBuilder;
import com.salable.sdk.client.api.cartitems.CartItemsRequestBuilder;
import com.salable.sdk.client.api.carts.CartsRequestBuilder;
import com.salable.sdk.client.api.checkout.CheckoutRequestBuilder;
import com.salable.sdk.client.api.currencyoptions.CurrencyOptionsRequestBuilder;
import com.salable.sdk.client.api.destinations.DestinationsRequestBuilder;
import com.salable.sdk.client.api.entitlements.EntitlementsRequestBuilder;
import com.salable.sdk.client.api.eventattempts.EventAttemptsRequestBuilder;
import com.salable.sdk.client.api.events.EventsRequestBuilder;
import com.salable.sdk.client.api.eventtypes.EventTypesRequestBuilder;
import com.salable.sdk.client.api.grantees.GranteesRequestBuilder;
import com.salable.sdk.client.api.groups.GroupsRequestBuilder;
import com.salable.sdk.client.api.lineitems.LineItemsRequestBuilder;
import com.salable.sdk.client.api.memberships.MembershipsRequestBuilder;
import com.salable.sdk.client.api.meters.MetersRequestBuilder;
import com.salable.sdk.client.api.owners.OwnersRequestBuilder;
import com.salable.sdk.client.api.paymentintegrations.PaymentIntegrationsRequestBuilder;
import com.salable.sdk.client.api.plans.PlansRequestBuilder;
import com.salable.sdk.client.api.prices.PricesRequestBuilder;
import com.salable.sdk.client.api.products.ProductsRequestBuilder;
import com.salable.sdk.client.api.receiptitems.ReceiptItemsRequestBuilder;
import com.salable.sdk.client.api.receipts.ReceiptsRequestBuilder;
import com.salable.sdk.client.api.signingkeys.SigningKeysRequestBuilder;
import com.salable.sdk.client.api.stripe.StripeRequestBuilder;
import com.salable.sdk.client.api.subscriptionplanlineitems.SubscriptionPlanLineItemsRequestBuilder;
import com.salable.sdk.client.api.subscriptionplans.SubscriptionPlansRequestBuilder;
import com.salable.sdk.client.api.subscriptions.SubscriptionsRequestBuilder;
import com.salable.sdk.client.api.tiers.TiersRequestBuilder;
import com.salable.sdk.client.api.tiertags.TierTagsRequestBuilder;
import com.salable.sdk.client.api.tokens.TokensRequestBuilder;
import com.salable.sdk.client.api.usage.UsageRequestBuilder;
import com.salable.sdk.client.api.usagerecords.UsageRecordsRequestBuilder;
import com.salable.sdk.client.api.webhooks.WebhooksRequestBuilder;
import java.util.HashMap;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /api
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ApiRequestBuilder extends BaseRequestBuilder {
    /**
     * The ai property
     * @return a {@link AiRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public AiRequestBuilder ai() {
        return new AiRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The apiKeys property
     * @return a {@link ApiKeysRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ApiKeysRequestBuilder apiKeys() {
        return new ApiKeysRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The cartItems property
     * @return a {@link CartItemsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CartItemsRequestBuilder cartItems() {
        return new CartItemsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The carts property
     * @return a {@link CartsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CartsRequestBuilder carts() {
        return new CartsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The checkout property
     * @return a {@link CheckoutRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CheckoutRequestBuilder checkout() {
        return new CheckoutRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The currencyOptions property
     * @return a {@link CurrencyOptionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CurrencyOptionsRequestBuilder currencyOptions() {
        return new CurrencyOptionsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The destinations property
     * @return a {@link DestinationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public DestinationsRequestBuilder destinations() {
        return new DestinationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The entitlements property
     * @return a {@link EntitlementsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EntitlementsRequestBuilder entitlements() {
        return new EntitlementsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The eventAttempts property
     * @return a {@link EventAttemptsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EventAttemptsRequestBuilder eventAttempts() {
        return new EventAttemptsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The events property
     * @return a {@link EventsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EventsRequestBuilder events() {
        return new EventsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The eventTypes property
     * @return a {@link EventTypesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EventTypesRequestBuilder eventTypes() {
        return new EventTypesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The grantees property
     * @return a {@link GranteesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public GranteesRequestBuilder grantees() {
        return new GranteesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The groups property
     * @return a {@link GroupsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public GroupsRequestBuilder groups() {
        return new GroupsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The lineItems property
     * @return a {@link LineItemsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public LineItemsRequestBuilder lineItems() {
        return new LineItemsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The memberships property
     * @return a {@link MembershipsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MembershipsRequestBuilder memberships() {
        return new MembershipsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The meters property
     * @return a {@link MetersRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public MetersRequestBuilder meters() {
        return new MetersRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The owners property
     * @return a {@link OwnersRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public OwnersRequestBuilder owners() {
        return new OwnersRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The paymentIntegrations property
     * @return a {@link PaymentIntegrationsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PaymentIntegrationsRequestBuilder paymentIntegrations() {
        return new PaymentIntegrationsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The plans property
     * @return a {@link PlansRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PlansRequestBuilder plans() {
        return new PlansRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The prices property
     * @return a {@link PricesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public PricesRequestBuilder prices() {
        return new PricesRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The products property
     * @return a {@link ProductsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ProductsRequestBuilder products() {
        return new ProductsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The receiptItems property
     * @return a {@link ReceiptItemsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ReceiptItemsRequestBuilder receiptItems() {
        return new ReceiptItemsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The receipts property
     * @return a {@link ReceiptsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public ReceiptsRequestBuilder receipts() {
        return new ReceiptsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The signingKeys property
     * @return a {@link SigningKeysRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SigningKeysRequestBuilder signingKeys() {
        return new SigningKeysRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The stripe property
     * @return a {@link StripeRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public StripeRequestBuilder stripe() {
        return new StripeRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The subscriptionPlanLineItems property
     * @return a {@link SubscriptionPlanLineItemsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SubscriptionPlanLineItemsRequestBuilder subscriptionPlanLineItems() {
        return new SubscriptionPlanLineItemsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The subscriptionPlans property
     * @return a {@link SubscriptionPlansRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SubscriptionPlansRequestBuilder subscriptionPlans() {
        return new SubscriptionPlansRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The subscriptions property
     * @return a {@link SubscriptionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public SubscriptionsRequestBuilder subscriptions() {
        return new SubscriptionsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The tiers property
     * @return a {@link TiersRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TiersRequestBuilder tiers() {
        return new TiersRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The tierTags property
     * @return a {@link TierTagsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TierTagsRequestBuilder tierTags() {
        return new TierTagsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The tokens property
     * @return a {@link TokensRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public TokensRequestBuilder tokens() {
        return new TokensRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The usage property
     * @return a {@link UsageRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UsageRequestBuilder usage() {
        return new UsageRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The usageRecords property
     * @return a {@link UsageRecordsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public UsageRecordsRequestBuilder usageRecords() {
        return new UsageRecordsRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * The webhooks property
     * @return a {@link WebhooksRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public WebhooksRequestBuilder webhooks() {
        return new WebhooksRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Instantiates a new {@link ApiRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ApiRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/api", pathParameters);
    }
    /**
     * Instantiates a new {@link ApiRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public ApiRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/api", rawUrl);
    }
}
