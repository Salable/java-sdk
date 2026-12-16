package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SavePlanRequestSchemaLineItemsPriceType implements ValuedEnum {
    Flat_rate("flat_rate"),
    Per_seat("per_seat"),
    Metered("metered"),
    Token("token");
    public final String value;
    SavePlanRequestSchemaLineItemsPriceType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SavePlanRequestSchemaLineItemsPriceType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "flat_rate": return Flat_rate;
            case "per_seat": return Per_seat;
            case "metered": return Metered;
            case "token": return Token;
            default: return null;
        }
    }
}
