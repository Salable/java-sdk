package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Enables a customer to update their personal information.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class FeaturesCustomerUpdate implements Parsable {
    /**
     * The customer fields that can be updated. Accepted values: `name`, `email`, `address`, `phone`, `shipping`.
     */
    private java.util.List<FeaturesCustomerUpdateAllowedUpdates> allowedUpdates;
    /**
     * Whether to enable this feature in the portal.
     */
    private Boolean enabled;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link FeaturesCustomerUpdate}
     */
    @jakarta.annotation.Nonnull
    public static FeaturesCustomerUpdate createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new FeaturesCustomerUpdate();
    }
    /**
     * Gets the allowedUpdates property value. The customer fields that can be updated. Accepted values: `name`, `email`, `address`, `phone`, `shipping`.
     * @return a {@link java.util.List<FeaturesCustomerUpdateAllowedUpdates>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<FeaturesCustomerUpdateAllowedUpdates> getAllowedUpdates() {
        return this.allowedUpdates;
    }
    /**
     * Gets the enabled property value. Whether to enable this feature in the portal.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getEnabled() {
        return this.enabled;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("allowedUpdates", (n) -> { this.setAllowedUpdates(n.getCollectionOfEnumValues(FeaturesCustomerUpdateAllowedUpdates::forValue)); });
        deserializerMap.put("enabled", (n) -> { this.setEnabled(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfEnumValues("allowedUpdates", this.getAllowedUpdates());
        writer.writeBooleanValue("enabled", this.getEnabled());
    }
    /**
     * Sets the allowedUpdates property value. The customer fields that can be updated. Accepted values: `name`, `email`, `address`, `phone`, `shipping`.
     * @param value Value to set for the allowedUpdates property.
     */
    public void setAllowedUpdates(@jakarta.annotation.Nullable final java.util.List<FeaturesCustomerUpdateAllowedUpdates> value) {
        this.allowedUpdates = value;
    }
    /**
     * Sets the enabled property value. Whether to enable this feature in the portal.
     * @param value Value to set for the enabled property.
     */
    public void setEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.enabled = value;
    }
}
