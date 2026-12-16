package com.salable.sdk.client.api.subscriptionplans.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetExpandQueryParameterType implements ValuedEnum {
    Plan("plan"),
    Subscription("subscription"),
    SubscriptionPlanLineItems("subscriptionPlanLineItems"),
    Owner("owner"),
    Group("group");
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
            case "plan": return Plan;
            case "subscription": return Subscription;
            case "subscriptionPlanLineItems": return SubscriptionPlanLineItems;
            case "owner": return Owner;
            case "group": return Group;
            default: return null;
        }
    }
}
