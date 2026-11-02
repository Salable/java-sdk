package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum SavePlanRequestSchemaLineItemsPricesInterval implements ValuedEnum {
    Day("day"),
    Week("week"),
    Month("month"),
    Year("year");
    public final String value;
    SavePlanRequestSchemaLineItemsPricesInterval(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static SavePlanRequestSchemaLineItemsPricesInterval forValue(@jakarta.annotation.Nonnull final String searchValue) {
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
