package com.salable.sdk.client.api.subscriptions.item.autorenew;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PutStatusQueryParameterType implements ValuedEnum {
    Enable("enable"),
    Disable("disable");
    public final String value;
    PutStatusQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PutStatusQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "enable": return Enable;
            case "disable": return Disable;
            default: return null;
        }
    }
}
