package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum BatchCartActionsRequestSchemaAction implements ValuedEnum {
    Abandon("abandon");
    public final String value;
    BatchCartActionsRequestSchemaAction(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static BatchCartActionsRequestSchemaAction forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "abandon": return Abandon;
            default: return null;
        }
    }
}
