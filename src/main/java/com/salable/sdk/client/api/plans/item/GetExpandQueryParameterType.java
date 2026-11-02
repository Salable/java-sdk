package com.salable.sdk.client.api.plans.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetExpandQueryParameterType implements ValuedEnum {
    Entitlements("entitlements"),
    LineItems("lineItems"),
    Product("product"),
    SubscriptionPlans("subscriptionPlans"),
    TierTag("tierTag");
    public final String value;
    GetExpandQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetExpandQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "entitlements": return Entitlements;
            case "lineItems": return LineItems;
            case "product": return Product;
            case "subscriptionPlans": return SubscriptionPlans;
            case "tierTag": return TierTag;
            default: return null;
        }
    }
}
