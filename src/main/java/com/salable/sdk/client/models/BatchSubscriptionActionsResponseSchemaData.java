package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BatchSubscriptionActionsResponseSchemaData implements Parsable {
    /**
     * The failed property
     */
    private Double failed;
    /**
     * The results property
     */
    private java.util.List<BatchSubscriptionActionsResponseSchemaDataResult> results;
    /**
     * The skipped property
     */
    private Double skipped;
    /**
     * The succeeded property
     */
    private Double succeeded;
    /**
     * The total property
     */
    private Double total;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link BatchSubscriptionActionsResponseSchemaData}
     */
    @jakarta.annotation.Nonnull
    public static BatchSubscriptionActionsResponseSchemaData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new BatchSubscriptionActionsResponseSchemaData();
    }
    /**
     * Gets the failed property value. The failed property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getFailed() {
        return this.failed;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("failed", (n) -> { this.setFailed(n.getDoubleValue()); });
        deserializerMap.put("results", (n) -> { this.setResults(n.getCollectionOfObjectValues(BatchSubscriptionActionsResponseSchemaDataResult::createFromDiscriminatorValue)); });
        deserializerMap.put("skipped", (n) -> { this.setSkipped(n.getDoubleValue()); });
        deserializerMap.put("succeeded", (n) -> { this.setSucceeded(n.getDoubleValue()); });
        deserializerMap.put("total", (n) -> { this.setTotal(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the results property value. The results property
     * @return a {@link java.util.List<BatchSubscriptionActionsResponseSchemaDataResult>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<BatchSubscriptionActionsResponseSchemaDataResult> getResults() {
        return this.results;
    }
    /**
     * Gets the skipped property value. The skipped property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSkipped() {
        return this.skipped;
    }
    /**
     * Gets the succeeded property value. The succeeded property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSucceeded() {
        return this.succeeded;
    }
    /**
     * Gets the total property value. The total property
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
        writer.writeDoubleValue("failed", this.getFailed());
        writer.writeCollectionOfObjectValues("results", this.getResults());
        writer.writeDoubleValue("skipped", this.getSkipped());
        writer.writeDoubleValue("succeeded", this.getSucceeded());
        writer.writeDoubleValue("total", this.getTotal());
    }
    /**
     * Sets the failed property value. The failed property
     * @param value Value to set for the failed property.
     */
    public void setFailed(@jakarta.annotation.Nullable final Double value) {
        this.failed = value;
    }
    /**
     * Sets the results property value. The results property
     * @param value Value to set for the results property.
     */
    public void setResults(@jakarta.annotation.Nullable final java.util.List<BatchSubscriptionActionsResponseSchemaDataResult> value) {
        this.results = value;
    }
    /**
     * Sets the skipped property value. The skipped property
     * @param value Value to set for the skipped property.
     */
    public void setSkipped(@jakarta.annotation.Nullable final Double value) {
        this.skipped = value;
    }
    /**
     * Sets the succeeded property value. The succeeded property
     * @param value Value to set for the succeeded property.
     */
    public void setSucceeded(@jakarta.annotation.Nullable final Double value) {
        this.succeeded = value;
    }
    /**
     * Sets the total property value. The total property
     * @param value Value to set for the total property.
     */
    public void setTotal(@jakarta.annotation.Nullable final Double value) {
        this.total = value;
    }
}
