package com.salable.sdk.client.api.events;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetTypesQueryParameterType implements ValuedEnum {
    Subscription_created("subscription_created"),
    Subscription_updated("subscription_updated"),
    Subscription_cancelled("subscription_cancelled"),
    Usage_finalised("usage_finalised"),
    Usage_recorded("usage_recorded"),
    Receipt_created("receipt_created"),
    Owner_updated("owner_updated"),
    Tokens_accrued("tokens_accrued"),
    Tokens_consumed("tokens_consumed"),
    Tokens_overage("tokens_overage"),
    Tokens_expired("tokens_expired"),
    Ping("ping");
    public final String value;
    GetTypesQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetTypesQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "subscription_created": return Subscription_created;
            case "subscription_updated": return Subscription_updated;
            case "subscription_cancelled": return Subscription_cancelled;
            case "usage_finalised": return Usage_finalised;
            case "usage_recorded": return Usage_recorded;
            case "receipt_created": return Receipt_created;
            case "owner_updated": return Owner_updated;
            case "tokens_accrued": return Tokens_accrued;
            case "tokens_consumed": return Tokens_consumed;
            case "tokens_overage": return Tokens_overage;
            case "tokens_expired": return Tokens_expired;
            case "ping": return Ping;
            default: return null;
        }
    }
}
