package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BatchCreateGranteesResponseSchemaData implements Parsable {
    /**
     * The number of duplicate or existing grantees that were not created.
     */
    private Double skipped;
    /**
     * The number of grantees that were created.
     */
    private Double succeeded;
    /**
     * The number of grantees submitted in the request.
     */
    private Double total;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link BatchCreateGranteesResponseSchemaData}
     */
    @jakarta.annotation.Nonnull
    public static BatchCreateGranteesResponseSchemaData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new BatchCreateGranteesResponseSchemaData();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("skipped", (n) -> { this.setSkipped(n.getDoubleValue()); });
        deserializerMap.put("succeeded", (n) -> { this.setSucceeded(n.getDoubleValue()); });
        deserializerMap.put("total", (n) -> { this.setTotal(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the skipped property value. The number of duplicate or existing grantees that were not created.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSkipped() {
        return this.skipped;
    }
    /**
     * Gets the succeeded property value. The number of grantees that were created.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSucceeded() {
        return this.succeeded;
    }
    /**
     * Gets the total property value. The number of grantees submitted in the request.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTotal() {
        return this.total;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("skipped", this.getSkipped());
        writer.writeDoubleValue("succeeded", this.getSucceeded());
        writer.writeDoubleValue("total", this.getTotal());
    }
    /**
     * Sets the skipped property value. The number of duplicate or existing grantees that were not created.
     * @param value Value to set for the skipped property.
     */
    public void setSkipped(@jakarta.annotation.Nullable final Double value) {
        this.skipped = value;
    }
    /**
     * Sets the succeeded property value. The number of grantees that were created.
     * @param value Value to set for the succeeded property.
     */
    public void setSucceeded(@jakarta.annotation.Nullable final Double value) {
        this.succeeded = value;
    }
    /**
     * Sets the total property value. The number of grantees submitted in the request.
     * @param value Value to set for the total property.
     */
    public void setTotal(@jakarta.annotation.Nullable final Double value) {
        this.total = value;
    }
}
