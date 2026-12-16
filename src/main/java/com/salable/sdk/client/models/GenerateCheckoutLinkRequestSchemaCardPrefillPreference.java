package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GenerateCheckoutLinkRequestSchemaCardPrefillPreference implements ValuedEnum {
    None("none"),
    Always("always"),
    Choice("choice");
    public final String value;
    GenerateCheckoutLinkRequestSchemaCardPrefillPreference(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GenerateCheckoutLinkRequestSchemaCardPrefillPreference forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "none": return None;
            case "always": return Always;
            case "choice": return Choice;
            default: return null;
        }
    }
}
