package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Controls how saved payment methods are handled. Options: &quot;always&quot; (always save), &quot;choice&quot; (customer chooses), &quot;none&quot; (never save). Defaults to product setting if not specified.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PostCardPrefillPreference implements ValuedEnum {
    None("none"),
    Always("always"),
    Choice("choice");
    public final String value;
    PostCardPrefillPreference(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PostCardPrefillPreference forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "none": return None;
            case "always": return Always;
            case "choice": return Choice;
            default: return null;
        }
    }
}
