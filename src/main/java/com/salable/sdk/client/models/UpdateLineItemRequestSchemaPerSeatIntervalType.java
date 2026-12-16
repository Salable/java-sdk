package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum UpdateLineItemRequestSchemaPerSeatIntervalType implements ValuedEnum {
    One_off("one_off"),
    Recurring("recurring");
    public final String value;
    UpdateLineItemRequestSchemaPerSeatIntervalType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static UpdateLineItemRequestSchemaPerSeatIntervalType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "one_off": return One_off;
            case "recurring": return Recurring;
            default: return null;
        }
    }
}
