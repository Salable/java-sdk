package com.salable.sdk.client.api.subscriptionplanlineitems.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetExpandQueryParameterType implements ValuedEnum {
    LineItem("lineItem"),
    SubscriptionPlan("subscriptionPlan");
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
            case "lineItem": return LineItem;
            case "subscriptionPlan": return SubscriptionPlan;
            default: return null;
        }
    }
}
