package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BatchSubscriptionActionsRequestSchema implements Parsable {
    /**
     * The action to perform on all provided subscriptions. One of `cancel`, `enable-auto-renew`, `disable-auto-renew`, `delete`. The `delete` action is only available in test mode.
     */
    private BatchSubscriptionActionsRequestSchemaAction action;
    /**
     * The IDs of the subscriptions to apply the action to. Maximum of 500 IDs per request.
     */
    private java.util.List<String> subscriptionIds;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link BatchSubscriptionActionsRequestSchema}
     */
    @jakarta.annotation.Nonnull
    public static BatchSubscriptionActionsRequestSchema createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new BatchSubscriptionActionsRequestSchema();
    }
    /**
     * Gets the action property value. The action to perform on all provided subscriptions. One of `cancel`, `enable-auto-renew`, `disable-auto-renew`, `delete`. The `delete` action is only available in test mode.
     * @return a {@link BatchSubscriptionActionsRequestSchemaAction}
     */
    @jakarta.annotation.Nullable
    public BatchSubscriptionActionsRequestSchemaAction getAction() {
        return this.action;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("action", (n) -> { this.setAction(n.getEnumValue(BatchSubscriptionActionsRequestSchemaAction::forValue)); });
        deserializerMap.put("subscriptionIds", (n) -> { this.setSubscriptionIds(n.getCollectionOfPrimitiveValues(String.class)); });
        return deserializerMap;
    }
    /**
     * Gets the subscriptionIds property value. The IDs of the subscriptions to apply the action to. Maximum of 500 IDs per request.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getSubscriptionIds() {
        return this.subscriptionIds;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("action", this.getAction());
        writer.writeCollectionOfPrimitiveValues("subscriptionIds", this.getSubscriptionIds());
    }
    /**
     * Sets the action property value. The action to perform on all provided subscriptions. One of `cancel`, `enable-auto-renew`, `disable-auto-renew`, `delete`. The `delete` action is only available in test mode.
     * @param value Value to set for the action property.
     */
    public void setAction(@jakarta.annotation.Nullable final BatchSubscriptionActionsRequestSchemaAction value) {
        this.action = value;
    }
    /**
     * Sets the subscriptionIds property value. The IDs of the subscriptions to apply the action to. Maximum of 500 IDs per request.
     * @param value Value to set for the subscriptionIds property.
     */
    public void setSubscriptionIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.subscriptionIds = value;
    }
}
