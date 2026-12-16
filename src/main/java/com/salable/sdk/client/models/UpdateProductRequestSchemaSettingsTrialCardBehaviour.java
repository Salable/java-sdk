package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * The default for whether a card is required at checkout for plans under this product. Applies only when trial days are set on the plan or in the checkout. `always` sets the card to be required, `if_required` sets the checkout to be cardless.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum UpdateProductRequestSchemaSettingsTrialCardBehaviour implements ValuedEnum {
    Always("always"),
    If_required("if_required");
    public final String value;
    UpdateProductRequestSchemaSettingsTrialCardBehaviour(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static UpdateProductRequestSchemaSettingsTrialCardBehaviour forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "always": return Always;
            case "if_required": return If_required;
            default: return null;
        }
    }
}
