package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum UpdateLineItemRequestSchemaFlatRateBillingScheme implements ValuedEnum {
    Fixed("fixed"),
    Per_unit("per_unit"),
    Tiered("tiered"),
    Flat_rate("flat_rate");
    public final String value;
    UpdateLineItemRequestSchemaFlatRateBillingScheme(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static UpdateLineItemRequestSchemaFlatRateBillingScheme forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "fixed": return Fixed;
            case "per_unit": return Per_unit;
            case "tiered": return Tiered;
            case "flat_rate": return Flat_rate;
            default: return null;
        }
    }
}
