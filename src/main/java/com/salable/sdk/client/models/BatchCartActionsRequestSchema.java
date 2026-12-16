package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BatchCartActionsRequestSchema implements Parsable {
    /**
     * The action property
     */
    private BatchCartActionsRequestSchemaAction action;
    /**
     * The cartIds property
     */
    private java.util.List<String> cartIds;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link BatchCartActionsRequestSchema}
     */
    @jakarta.annotation.Nonnull
    public static BatchCartActionsRequestSchema createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new BatchCartActionsRequestSchema();
    }
    /**
     * Gets the action property value. The action property
     * @return a {@link BatchCartActionsRequestSchemaAction}
     */
    @jakarta.annotation.Nullable
    public BatchCartActionsRequestSchemaAction getAction() {
        return this.action;
    }
    /**
     * Gets the cartIds property value. The cartIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getCartIds() {
        return this.cartIds;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("action", (n) -> { this.setAction(n.getEnumValue(BatchCartActionsRequestSchemaAction::forValue)); });
        deserializerMap.put("cartIds", (n) -> { this.setCartIds(n.getCollectionOfPrimitiveValues(String.class)); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("action", this.getAction());
        writer.writeCollectionOfPrimitiveValues("cartIds", this.getCartIds());
    }
    /**
     * Sets the action property value. The action property
     * @param value Value to set for the action property.
     */
    public void setAction(@jakarta.annotation.Nullable final BatchCartActionsRequestSchemaAction value) {
        this.action = value;
    }
    /**
     * Sets the cartIds property value. The cartIds property
     * @param value Value to set for the cartIds property.
     */
    public void setCartIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.cartIds = value;
    }
}
