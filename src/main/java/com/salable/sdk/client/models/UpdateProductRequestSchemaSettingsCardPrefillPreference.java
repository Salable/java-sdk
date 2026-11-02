package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Controls whether to prefill the customer&apos;s saved card details at checkout. One of `none`, `always`, `choice`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum UpdateProductRequestSchemaSettingsCardPrefillPreference implements ValuedEnum {
    None("none"),
    Always("always"),
    Choice("choice");
    public final String value;
    UpdateProductRequestSchemaSettingsCardPrefillPreference(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static UpdateProductRequestSchemaSettingsCardPrefillPreference forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "none": return None;
            case "always": return Always;
            case "choice": return Choice;
            default: return null;
        }
    }
}
