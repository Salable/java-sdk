package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SavePlanRequestSchema implements Parsable {
    /**
     * The archivedAt property
     */
    private OffsetDateTime archivedAt;
    /**
     * The entitlements property
     */
    private java.util.List<String> entitlements;
    /**
     * The id property
     */
    private String id;
    /**
     * The isActive property
     */
    private Boolean isActive;
    /**
     * The isPerpetual property
     */
    private Boolean isPerpetual;
    /**
     * The lineItems property
     */
    private java.util.List<SavePlanRequestSchemaLineItems> lineItems;
    /**
     * The name property
     */
    private String name;
    /**
     * The productId property
     */
    private String productId;
    /**
     * The tierTag property
     */
    private String tierTag;
    /**
     * The trialPeriodDays property
     */
    private Double trialPeriodDays;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SavePlanRequestSchema}
     */
    @jakarta.annotation.Nonnull
    public static SavePlanRequestSchema createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SavePlanRequestSchema();
    }
    /**
     * Gets the archivedAt property value. The archivedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getArchivedAt() {
        return this.archivedAt;
    }
    /**
     * Gets the entitlements property value. The entitlements property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getEntitlements() {
        return this.entitlements;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("archivedAt", (n) -> { this.setArchivedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("entitlements", (n) -> { this.setEntitlements(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("isActive", (n) -> { this.setIsActive(n.getBooleanValue()); });
        deserializerMap.put("isPerpetual", (n) -> { this.setIsPerpetual(n.getBooleanValue()); });
        deserializerMap.put("lineItems", (n) -> { this.setLineItems(n.getCollectionOfObjectValues(SavePlanRequestSchemaLineItems::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("productId", (n) -> { this.setProductId(n.getStringValue()); });
        deserializerMap.put("tierTag", (n) -> { this.setTierTag(n.getStringValue()); });
        deserializerMap.put("trialPeriodDays", (n) -> { this.setTrialPeriodDays(n.getDoubleValue()); });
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
     * Gets the isActive property value. The isActive property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsActive() {
        return this.isActive;
    }
    /**
     * Gets the isPerpetual property value. The isPerpetual property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsPerpetual() {
        return this.isPerpetual;
    }
    /**
     * Gets the lineItems property value. The lineItems property
     * @return a {@link java.util.List<SavePlanRequestSchemaLineItems>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<SavePlanRequestSchemaLineItems> getLineItems() {
        return this.lineItems;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the productId property value. The productId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProductId() {
        return this.productId;
    }
    /**
     * Gets the tierTag property value. The tierTag property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTierTag() {
        return this.tierTag;
    }
    /**
     * Gets the trialPeriodDays property value. The trialPeriodDays property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTrialPeriodDays() {
        return this.trialPeriodDays;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("archivedAt", this.getArchivedAt());
        writer.writeCollectionOfPrimitiveValues("entitlements", this.getEntitlements());
        writer.writeStringValue("id", this.getId());
        writer.writeBooleanValue("isActive", this.getIsActive());
        writer.writeBooleanValue("isPerpetual", this.getIsPerpetual());
        writer.writeCollectionOfObjectValues("lineItems", this.getLineItems());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("productId", this.getProductId());
        writer.writeStringValue("tierTag", this.getTierTag());
        writer.writeDoubleValue("trialPeriodDays", this.getTrialPeriodDays());
    }
    /**
     * Sets the archivedAt property value. The archivedAt property
     * @param value Value to set for the archivedAt property.
     */
    public void setArchivedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.archivedAt = value;
    }
    /**
     * Sets the entitlements property value. The entitlements property
     * @param value Value to set for the entitlements property.
     */
    public void setEntitlements(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.entitlements = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the isActive property value. The isActive property
     * @param value Value to set for the isActive property.
     */
    public void setIsActive(@jakarta.annotation.Nullable final Boolean value) {
        this.isActive = value;
    }
    /**
     * Sets the isPerpetual property value. The isPerpetual property
     * @param value Value to set for the isPerpetual property.
     */
    public void setIsPerpetual(@jakarta.annotation.Nullable final Boolean value) {
        this.isPerpetual = value;
    }
    /**
     * Sets the lineItems property value. The lineItems property
     * @param value Value to set for the lineItems property.
     */
    public void setLineItems(@jakarta.annotation.Nullable final java.util.List<SavePlanRequestSchemaLineItems> value) {
        this.lineItems = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the productId property value. The productId property
     * @param value Value to set for the productId property.
     */
    public void setProductId(@jakarta.annotation.Nullable final String value) {
        this.productId = value;
    }
    /**
     * Sets the tierTag property value. The tierTag property
     * @param value Value to set for the tierTag property.
     */
    public void setTierTag(@jakarta.annotation.Nullable final String value) {
        this.tierTag = value;
    }
    /**
     * Sets the trialPeriodDays property value. The trialPeriodDays property
     * @param value Value to set for the trialPeriodDays property.
     */
    public void setTrialPeriodDays(@jakarta.annotation.Nullable final Double value) {
        this.trialPeriodDays = value;
    }
}
