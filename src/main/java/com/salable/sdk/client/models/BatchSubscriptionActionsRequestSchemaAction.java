package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * The action to perform on all provided subscriptions. One of `cancel`, `enable-auto-renew`, `disable-auto-renew`, `delete`. The `delete` action is only available in test mode.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum BatchSubscriptionActionsRequestSchemaAction implements ValuedEnum {
    Cancel("cancel"),
    EnableAutoRenew("enable-auto-renew"),
    DisableAutoRenew("disable-auto-renew"),
    Delete("delete");
    public final String value;
    BatchSubscriptionActionsRequestSchemaAction(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static BatchSubscriptionActionsRequestSchemaAction forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "cancel": return Cancel;
            case "enable-auto-renew": return EnableAutoRenew;
            case "disable-auto-renew": return DisableAutoRenew;
            case "delete": return Delete;
            default: return null;
        }
    }
}
