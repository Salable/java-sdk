package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Whether a card is required at checkout. Applies only when trial days are set on a plan or in the checkout. `always` sets the card to be required, `if_required` sets the checkout to be cardless but cannot be used if any one-off line items are included on any of the plans. This is only required when the plans&apos; parent product settings have differing trial card behaviour.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GenerateCheckoutLinkRequestSchemaPaymentMethodCollection implements ValuedEnum {
    Always("always"),
    If_required("if_required");
    public final String value;
    GenerateCheckoutLinkRequestSchemaPaymentMethodCollection(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GenerateCheckoutLinkRequestSchemaPaymentMethodCollection forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "always": return Always;
            case "if_required": return If_required;
            default: return null;
        }
    }
}
