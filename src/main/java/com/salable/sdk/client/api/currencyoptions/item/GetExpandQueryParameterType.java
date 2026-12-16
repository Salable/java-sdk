package com.salable.sdk.client.api.currencyoptions.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetExpandQueryParameterType implements ValuedEnum {
    Tiers("tiers");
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
            case "tiers": return Tiers;
            default: return null;
        }
    }
}
