package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Composed type wrapper for classes {@link UpdateLineItemRequestSchemaFlatRate}, {@link UpdateLineItemRequestSchemaMetered}, {@link UpdateLineItemRequestSchemaPerSeat}, {@link UpdateLineItemRequestSchemaToken}
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class UpdateLineItemRequestSchema implements ComposedTypeWrapper, Parsable {
    /**
     * Composed type representation for type {@link UpdateLineItemRequestSchemaFlatRate}
     */
    private UpdateLineItemRequestSchemaFlatRate updateLineItemRequestSchemaFlatRate;
    /**
     * Composed type representation for type {@link UpdateLineItemRequestSchemaMetered}
     */
    private UpdateLineItemRequestSchemaMetered updateLineItemRequestSchemaMetered;
    /**
     * Composed type representation for type {@link UpdateLineItemRequestSchemaPerSeat}
     */
    private UpdateLineItemRequestSchemaPerSeat updateLineItemRequestSchemaPerSeat;
    /**
     * Composed type representation for type {@link UpdateLineItemRequestSchemaToken}
     */
    private UpdateLineItemRequestSchemaToken updateLineItemRequestSchemaToken;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link UpdateLineItemRequestSchema}
     */
    @jakarta.annotation.Nonnull
    public static UpdateLineItemRequestSchema createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        final UpdateLineItemRequestSchema result = new UpdateLineItemRequestSchema();
        result.setUpdateLineItemRequestSchemaFlatRate(new UpdateLineItemRequestSchemaFlatRate());
        result.setUpdateLineItemRequestSchemaMetered(new UpdateLineItemRequestSchemaMetered());
        result.setUpdateLineItemRequestSchemaPerSeat(new UpdateLineItemRequestSchemaPerSeat());
        result.setUpdateLineItemRequestSchemaToken(new UpdateLineItemRequestSchemaToken());
        return result;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        if (this.getUpdateLineItemRequestSchemaFlatRate() != null || this.getUpdateLineItemRequestSchemaMetered() != null || this.getUpdateLineItemRequestSchemaPerSeat() != null || this.getUpdateLineItemRequestSchemaToken() != null) {
            return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getUpdateLineItemRequestSchemaFlatRate(), this.getUpdateLineItemRequestSchemaMetered(), this.getUpdateLineItemRequestSchemaPerSeat(), this.getUpdateLineItemRequestSchemaToken());
        }
        return new HashMap<String, java.util.function.Consumer<ParseNode>>();
    }
    /**
     * Gets the UpdateLineItemRequestSchemaFlatRate property value. Composed type representation for type {@link UpdateLineItemRequestSchemaFlatRate}
     * @return a {@link UpdateLineItemRequestSchemaFlatRate}
     */
    @jakarta.annotation.Nullable
    public UpdateLineItemRequestSchemaFlatRate getUpdateLineItemRequestSchemaFlatRate() {
        return this.updateLineItemRequestSchemaFlatRate;
    }
    /**
     * Gets the UpdateLineItemRequestSchemaMetered property value. Composed type representation for type {@link UpdateLineItemRequestSchemaMetered}
     * @return a {@link UpdateLineItemRequestSchemaMetered}
     */
    @jakarta.annotation.Nullable
    public UpdateLineItemRequestSchemaMetered getUpdateLineItemRequestSchemaMetered() {
        return this.updateLineItemRequestSchemaMetered;
    }
    /**
     * Gets the UpdateLineItemRequestSchemaPerSeat property value. Composed type representation for type {@link UpdateLineItemRequestSchemaPerSeat}
     * @return a {@link UpdateLineItemRequestSchemaPerSeat}
     */
    @jakarta.annotation.Nullable
    public UpdateLineItemRequestSchemaPerSeat getUpdateLineItemRequestSchemaPerSeat() {
        return this.updateLineItemRequestSchemaPerSeat;
    }
    /**
     * Gets the UpdateLineItemRequestSchemaToken property value. Composed type representation for type {@link UpdateLineItemRequestSchemaToken}
     * @return a {@link UpdateLineItemRequestSchemaToken}
     */
    @jakarta.annotation.Nullable
    public UpdateLineItemRequestSchemaToken getUpdateLineItemRequestSchemaToken() {
        return this.updateLineItemRequestSchemaToken;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue(null, this.getUpdateLineItemRequestSchemaFlatRate(), this.getUpdateLineItemRequestSchemaMetered(), this.getUpdateLineItemRequestSchemaPerSeat(), this.getUpdateLineItemRequestSchemaToken());
    }
    /**
     * Sets the UpdateLineItemRequestSchemaFlatRate property value. Composed type representation for type {@link UpdateLineItemRequestSchemaFlatRate}
     * @param value Value to set for the UpdateLineItemRequestSchemaFlatRate property.
     */
    public void setUpdateLineItemRequestSchemaFlatRate(@jakarta.annotation.Nullable final UpdateLineItemRequestSchemaFlatRate value) {
        this.updateLineItemRequestSchemaFlatRate = value;
    }
    /**
     * Sets the UpdateLineItemRequestSchemaMetered property value. Composed type representation for type {@link UpdateLineItemRequestSchemaMetered}
     * @param value Value to set for the UpdateLineItemRequestSchemaMetered property.
     */
    public void setUpdateLineItemRequestSchemaMetered(@jakarta.annotation.Nullable final UpdateLineItemRequestSchemaMetered value) {
        this.updateLineItemRequestSchemaMetered = value;
    }
    /**
     * Sets the UpdateLineItemRequestSchemaPerSeat property value. Composed type representation for type {@link UpdateLineItemRequestSchemaPerSeat}
     * @param value Value to set for the UpdateLineItemRequestSchemaPerSeat property.
     */
    public void setUpdateLineItemRequestSchemaPerSeat(@jakarta.annotation.Nullable final UpdateLineItemRequestSchemaPerSeat value) {
        this.updateLineItemRequestSchemaPerSeat = value;
    }
    /**
     * Sets the UpdateLineItemRequestSchemaToken property value. Composed type representation for type {@link UpdateLineItemRequestSchemaToken}
     * @param value Value to set for the UpdateLineItemRequestSchemaToken property.
     */
    public void setUpdateLineItemRequestSchemaToken(@jakarta.annotation.Nullable final UpdateLineItemRequestSchemaToken value) {
        this.updateLineItemRequestSchemaToken = value;
    }
}
