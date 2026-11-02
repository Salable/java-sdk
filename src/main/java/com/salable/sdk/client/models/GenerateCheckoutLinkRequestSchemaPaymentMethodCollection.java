package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Controls whether Stripe always collects a payment method for subscription Checkout or only collects one when payment is due. If any plans contain one-off line items, the payment method collection will fallback to `always`. Defaults to `always`.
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
