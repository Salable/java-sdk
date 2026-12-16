package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BatchReceiptActionsRequestSchema implements Parsable {
    /**
     * The action property
     */
    private BatchReceiptActionsRequestSchemaAction action;
    /**
     * The receiptIds property
     */
    private java.util.List<String> receiptIds;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link BatchReceiptActionsRequestSchema}
     */
    @jakarta.annotation.Nonnull
    public static BatchReceiptActionsRequestSchema createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new BatchReceiptActionsRequestSchema();
    }
    /**
     * Gets the action property value. The action property
     * @return a {@link BatchReceiptActionsRequestSchemaAction}
     */
    @jakarta.annotation.Nullable
    public BatchReceiptActionsRequestSchemaAction getAction() {
        return this.action;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("action", (n) -> { this.setAction(n.getEnumValue(BatchReceiptActionsRequestSchemaAction::forValue)); });
        deserializerMap.put("receiptIds", (n) -> { this.setReceiptIds(n.getCollectionOfPrimitiveValues(String.class)); });
        return deserializerMap;
    }
    /**
     * Gets the receiptIds property value. The receiptIds property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getReceiptIds() {
        return this.receiptIds;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("action", this.getAction());
        writer.writeCollectionOfPrimitiveValues("receiptIds", this.getReceiptIds());
    }
    /**
     * Sets the action property value. The action property
     * @param value Value to set for the action property.
     */
    public void setAction(@jakarta.annotation.Nullable final BatchReceiptActionsRequestSchemaAction value) {
        this.action = value;
    }
    /**
     * Sets the receiptIds property value. The receiptIds property
     * @param value Value to set for the receiptIds property.
     */
    public void setReceiptIds(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.receiptIds = value;
    }
}
