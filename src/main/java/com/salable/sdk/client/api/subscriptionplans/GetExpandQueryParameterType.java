package com.salable.sdk.client.api.subscriptionplans;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetExpandQueryParameterType implements ValuedEnum {
    SubscriptionPlanLineItems("subscriptionPlanLineItems"),
    Plan("plan");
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
            case "subscriptionPlanLineItems": return SubscriptionPlanLineItems;
            case "plan": return Plan;
            default: return null;
        }
    }
}
