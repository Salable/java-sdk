package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class GetLineItemDetailSchemaDataPricesData implements Parsable {
    /**
     * The archivedAt property
     */
    private String archivedAt;
    /**
     * The createdAt property
     */
    private String createdAt;
    /**
     * The id property
     */
    private String id;
    /**
     * The interval property
     */
    private UntypedNode interval;
    /**
     * The intervalCount property
     */
    private Integer intervalCount;
    /**
     * The lineItemId property
     */
    private String lineItemId;
    /**
     * The organisation property
     */
    private String organisation;
    /**
     * The stripePriceId property
     */
    private String stripePriceId;
    /**
     * The updatedAt property
     */
    private String updatedAt;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link GetLineItemDetailSchemaDataPricesData}
     */
    @jakarta.annotation.Nonnull
    public static GetLineItemDetailSchemaDataPricesData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new GetLineItemDetailSchemaDataPricesData();
    }
    /**
     * Gets the archivedAt property value. The archivedAt property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getArchivedAt() {
        return this.archivedAt;
    }
    /**
     * Gets the createdAt property value. The createdAt property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreatedAt() {
        return this.createdAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("archivedAt", (n) -> { this.setArchivedAt(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("interval", (n) -> { this.setInterval(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("intervalCount", (n) -> { this.setIntervalCount(n.getIntegerValue()); });
        deserializerMap.put("lineItemId", (n) -> { this.setLineItemId(n.getStringValue()); });
        deserializerMap.put("organisation", (n) -> { this.setOrganisation(n.getStringValue()); });
        deserializerMap.put("stripePriceId", (n) -> { this.setStripePriceId(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the interval property value. The interval property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getInterval() {
        return this.interval;
    }
    /**
     * Gets the intervalCount property value. The intervalCount property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getIntervalCount() {
        return this.intervalCount;
    }
    /**
     * Gets the lineItemId property value. The lineItemId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLineItemId() {
        return this.lineItemId;
    }
    /**
     * Gets the organisation property value. The organisation property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOrganisation() {
        return this.organisation;
    }
    /**
     * Gets the stripePriceId property value. The stripePriceId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStripePriceId() {
        return this.stripePriceId;
    }
    /**
     * Gets the updatedAt property value. The updatedAt property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUpdatedAt() {
        return this.updatedAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("archivedAt", this.getArchivedAt());
        writer.writeStringValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("interval", this.getInterval());
        writer.writeIntegerValue("intervalCount", this.getIntervalCount());
        writer.writeStringValue("lineItemId", this.getLineItemId());
        writer.writeStringValue("organisation", this.getOrganisation());
        writer.writeStringValue("stripePriceId", this.getStripePriceId());
        writer.writeStringValue("updatedAt", this.getUpdatedAt());
    }
    /**
     * Sets the archivedAt property value. The archivedAt property
     * @param value Value to set for the archivedAt property.
     */
    public void setArchivedAt(@jakarta.annotation.Nullable final String value) {
        this.archivedAt = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final String value) {
        this.createdAt = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the interval property value. The interval property
     * @param value Value to set for the interval property.
     */
    public void setInterval(@jakarta.annotation.Nullable final UntypedNode value) {
        this.interval = value;
    }
    /**
     * Sets the intervalCount property value. The intervalCount property
     * @param value Value to set for the intervalCount property.
     */
    public void setIntervalCount(@jakarta.annotation.Nullable final Integer value) {
        this.intervalCount = value;
    }
    /**
     * Sets the lineItemId property value. The lineItemId property
     * @param value Value to set for the lineItemId property.
     */
    public void setLineItemId(@jakarta.annotation.Nullable final String value) {
        this.lineItemId = value;
    }
    /**
     * Sets the organisation property value. The organisation property
     * @param value Value to set for the organisation property.
     */
    public void setOrganisation(@jakarta.annotation.Nullable final String value) {
        this.organisation = value;
    }
    /**
     * Sets the stripePriceId property value. The stripePriceId property
     * @param value Value to set for the stripePriceId property.
     */
    public void setStripePriceId(@jakarta.annotation.Nullable final String value) {
        this.stripePriceId = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final String value) {
        this.updatedAt = value;
    }
}
