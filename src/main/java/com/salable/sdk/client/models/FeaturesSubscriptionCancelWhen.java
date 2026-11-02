package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * `now` cancels the subscription immediately. `end` schedules cancellation at the end of the current billing period.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum FeaturesSubscriptionCancelWhen implements ValuedEnum {
    Now("now"),
    End("end");
    public final String value;
    FeaturesSubscriptionCancelWhen(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static FeaturesSubscriptionCancelWhen forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "now": return Now;
            case "end": return End;
            default: return null;
        }
    }
}
