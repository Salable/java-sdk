package com.salable.sdk.client.api.plans;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIntervalQueryParameterType implements ValuedEnum {
    Day("day"),
    Week("week"),
    Month("month"),
    Year("year"),
    One_off("one_off");
    public final String value;
    GetIntervalQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetIntervalQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "day": return Day;
            case "week": return Week;
            case "month": return Month;
            case "year": return Year;
            case "one_off": return One_off;
            default: return null;
        }
    }
}
