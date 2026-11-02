package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum BatchReceiptActionsRequestSchemaAction implements ValuedEnum {
    Delete("delete");
    public final String value;
    BatchReceiptActionsRequestSchemaAction(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static BatchReceiptActionsRequestSchemaAction forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "delete": return Delete;
            default: return null;
        }
    }
}
