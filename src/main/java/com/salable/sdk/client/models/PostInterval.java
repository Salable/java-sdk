package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * The billing interval for recurring charges (e.g., month, year). Required for subscription mode. Set to null for one-time payments.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PostInterval implements ValuedEnum {
    Day("day"),
    Week("week"),
    Month("month"),
    Year("year");
    public final String value;
    PostInterval(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PostInterval forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "day": return Day;
            case "week": return Week;
            case "month": return Month;
            case "year": return Year;
            default: return null;
        }
    }
}
