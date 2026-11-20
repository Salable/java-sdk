package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SavePlanRequestSchemaLineItemsTokenResetBehaviour implements ValuedEnum {
    Reset("reset"),
    Accumulate("accumulate");
    public final String value;
    SavePlanRequestSchemaLineItemsTokenResetBehaviour(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SavePlanRequestSchemaLineItemsTokenResetBehaviour forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "reset": return Reset;
            case "accumulate": return Accumulate;
            default: return null;
        }
    }
}
