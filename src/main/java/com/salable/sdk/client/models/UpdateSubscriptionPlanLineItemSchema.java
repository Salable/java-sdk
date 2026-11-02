package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class UpdateSubscriptionPlanLineItemSchema implements Parsable {
    /**
     * Controls how Stripe handles proration when the quantity changes mid-billing-period. One of `always_invoice`, `create_prorations`, `none`.
     */
    private UpdateSubscriptionPlanLineItemSchemaProration proration;
    /**
     * The new quantity for this subscription plan line item. Must be within the line item&apos;s minimum and maximum allowed quantities, and cannot be less than the number of current grantees on the attached group.
     */
    private Double quantity;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link UpdateSubscriptionPlanLineItemSchema}
     */
    @jakarta.annotation.Nonnull
    public static UpdateSubscriptionPlanLineItemSchema createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new UpdateSubscriptionPlanLineItemSchema();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("proration", (n) -> { this.setProration(n.getEnumValue(UpdateSubscriptionPlanLineItemSchemaProration::forValue)); });
        deserializerMap.put("quantity", (n) -> { this.setQuantity(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the proration property value. Controls how Stripe handles proration when the quantity changes mid-billing-period. One of `always_invoice`, `create_prorations`, `none`.
     * @return a {@link UpdateSubscriptionPlanLineItemSchemaProration}
     */
    @jakarta.annotation.Nullable
    public UpdateSubscriptionPlanLineItemSchemaProration getProration() {
        return this.proration;
    }
    /**
     * Gets the quantity property value. The new quantity for this subscription plan line item. Must be within the line item&apos;s minimum and maximum allowed quantities, and cannot be less than the number of current grantees on the attached group.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getQuantity() {
        return this.quantity;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("proration", this.getProration());
        writer.writeDoubleValue("quantity", this.getQuantity());
    }
    /**
     * Sets the proration property value. Controls how Stripe handles proration when the quantity changes mid-billing-period. One of `always_invoice`, `create_prorations`, `none`.
     * @param value Value to set for the proration property.
     */
    public void setProration(@jakarta.annotation.Nullable final UpdateSubscriptionPlanLineItemSchemaProration value) {
        this.proration = value;
    }
    /**
     * Sets the quantity property value. The new quantity for this subscription plan line item. Must be within the line item&apos;s minimum and maximum allowed quantities, and cannot be less than the number of current grantees on the attached group.
     * @param value Value to set for the quantity property.
     */
    public void setQuantity(@jakarta.annotation.Nullable final Double value) {
        this.quantity = value;
    }
}
