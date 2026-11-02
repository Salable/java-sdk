package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Controls how Stripe handles proration when items change mid-billing-period. Required for paid subscriptions; not applicable to Salable-only subscriptions. One of `always_invoice`, `create_prorations`, `none`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum UpdateSubscriptionItemsRequestSchemaProration implements ValuedEnum {
    Always_invoice("always_invoice"),
    Create_prorations("create_prorations"),
    None("none");
    public final String value;
    UpdateSubscriptionItemsRequestSchemaProration(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static UpdateSubscriptionItemsRequestSchemaProration forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "always_invoice": return Always_invoice;
            case "create_prorations": return Create_prorations;
            case "none": return None;
            default: return null;
        }
    }
}
