package com.salable.sdk.client.api.owners.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetExpandQueryParameterType implements ValuedEnum {
    Carts("carts"),
    Subscriptions("subscriptions"),
    Groups("groups"),
    Receipts("receipts");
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
            case "carts": return Carts;
            case "subscriptions": return Subscriptions;
            case "groups": return Groups;
            case "receipts": return Receipts;
            default: return null;
        }
    }
}
