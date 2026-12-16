package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Enables a customer to cancel their subscription.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class FeaturesSubscriptionCancel implements Parsable {
    /**
     * Whether to enable this feature in the portal.
     */
    private Boolean enabled;
    /**
     * `now` cancels the subscription immediately. `end` schedules cancellation at the end of the current billing period.
     */
    private FeaturesSubscriptionCancelWhen when;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link FeaturesSubscriptionCancel}
     */
    @jakarta.annotation.Nonnull
    public static FeaturesSubscriptionCancel createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new FeaturesSubscriptionCancel();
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
        deserializerMap.put("enabled", (n) -> { this.setEnabled(n.getBooleanValue()); });
        deserializerMap.put("when", (n) -> { this.setWhen(n.getEnumValue(FeaturesSubscriptionCancelWhen::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the when property value. `now` cancels the subscription immediately. `end` schedules cancellation at the end of the current billing period.
     * @return a {@link FeaturesSubscriptionCancelWhen}
     */
    @jakarta.annotation.Nullable
    public FeaturesSubscriptionCancelWhen getWhen() {
        return this.when;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("enabled", this.getEnabled());
        writer.writeEnumValue("when", this.getWhen());
    }
    /**
     * Sets the enabled property value. Whether to enable this feature in the portal.
     * @param value Value to set for the enabled property.
     */
    public void setEnabled(@jakarta.annotation.Nullable final Boolean value) {
        this.enabled = value;
    }
    /**
     * Sets the when property value. `now` cancels the subscription immediately. `end` schedules cancellation at the end of the current billing period.
     * @param value Value to set for the when property.
     */
    public void setWhen(@jakarta.annotation.Nullable final FeaturesSubscriptionCancelWhen value) {
        this.when = value;
    }
}
