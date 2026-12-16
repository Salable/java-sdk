package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CustomerUpdateAllowedUpdates implements ValuedEnum {
    Name("name"),
    Email("email"),
    Address("address"),
    Phone("phone"),
    Shipping("shipping");
    public final String value;
    CustomerUpdateAllowedUpdates(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CustomerUpdateAllowedUpdates forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "name": return Name;
            case "email": return Email;
            case "address": return Address;
            case "phone": return Phone;
            case "shipping": return Shipping;
            default: return null;
        }
    }
}
