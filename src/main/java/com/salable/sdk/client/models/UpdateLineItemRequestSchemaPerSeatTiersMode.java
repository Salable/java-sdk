package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum UpdateLineItemRequestSchemaPerSeatTiersMode implements ValuedEnum {
    Graduated("graduated"),
    Volume("volume");
    public final String value;
    UpdateLineItemRequestSchemaPerSeatTiersMode(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static UpdateLineItemRequestSchemaPerSeatTiersMode forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "graduated": return Graduated;
            case "volume": return Volume;
            default: return null;
        }
    }
}
