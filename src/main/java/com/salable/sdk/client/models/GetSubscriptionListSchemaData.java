package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class GetSubscriptionListSchemaData implements Parsable {
    /**
     * The cancelAtPeriodEnd property
     */
    private Boolean cancelAtPeriodEnd;
    /**
     * The cancelledAt property
     */
    private String cancelledAt;
    /**
     * The createdAt property
     */
    private String createdAt;
    /**
     * The currencyShortCode property
     */
    private String currencyShortCode;
    /**
     * The customerId property
     */
    private String customerId;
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
     * The isPerpetual property
     */
    private Boolean isPerpetual;
    /**
     * The isSalableOnly property
     */
    private Boolean isSalableOnly;
    /**
     * The organisation property
     */
    private String organisation;
    /**
     * The owner property
     */
    private GetSubscriptionListSchemaDataOwner owner;
    /**
     * The ownerId property
     */
    private String ownerId;
    /**
     * The startDate property
     */
    private String startDate;
    /**
     * The status property
     */
    private String status;
    /**
     * The stripeSubscriptionId property
     */
    private String stripeSubscriptionId;
    /**
     * The subscriptionPlans property
     */
    private GetSubscriptionListSchemaDataSubscriptionPlansLi subscriptionPlans;
    /**
     * The updatedAt property
     */
    private String updatedAt;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link GetSubscriptionListSchemaData}
     */
    @jakarta.annotation.Nonnull
    public static GetSubscriptionListSchemaData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new GetSubscriptionListSchemaData();
    }
    /**
     * Gets the cancelAtPeriodEnd property value. The cancelAtPeriodEnd property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCancelAtPeriodEnd() {
        return this.cancelAtPeriodEnd;
    }
    /**
     * Gets the cancelledAt property value. The cancelledAt property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCancelledAt() {
        return this.cancelledAt;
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
     * Gets the currencyShortCode property value. The currencyShortCode property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCurrencyShortCode() {
        return this.currencyShortCode;
    }
    /**
     * Gets the customerId property value. The customerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerId() {
        return this.customerId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(18);
        deserializerMap.put("cancelAtPeriodEnd", (n) -> { this.setCancelAtPeriodEnd(n.getBooleanValue()); });
        deserializerMap.put("cancelledAt", (n) -> { this.setCancelledAt(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getStringValue()); });
        deserializerMap.put("currencyShortCode", (n) -> { this.setCurrencyShortCode(n.getStringValue()); });
        deserializerMap.put("customerId", (n) -> { this.setCustomerId(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("interval", (n) -> { this.setInterval(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("intervalCount", (n) -> { this.setIntervalCount(n.getIntegerValue()); });
        deserializerMap.put("isPerpetual", (n) -> { this.setIsPerpetual(n.getBooleanValue()); });
        deserializerMap.put("isSalableOnly", (n) -> { this.setIsSalableOnly(n.getBooleanValue()); });
        deserializerMap.put("organisation", (n) -> { this.setOrganisation(n.getStringValue()); });
        deserializerMap.put("owner", (n) -> { this.setOwner(n.getObjectValue(GetSubscriptionListSchemaDataOwner::createFromDiscriminatorValue)); });
        deserializerMap.put("ownerId", (n) -> { this.setOwnerId(n.getStringValue()); });
        deserializerMap.put("startDate", (n) -> { this.setStartDate(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getStringValue()); });
        deserializerMap.put("stripeSubscriptionId", (n) -> { this.setStripeSubscriptionId(n.getStringValue()); });
        deserializerMap.put("subscriptionPlans", (n) -> { this.setSubscriptionPlans(n.getObjectValue(GetSubscriptionListSchemaDataSubscriptionPlansLi::createFromDiscriminatorValue)); });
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
     * Gets the isPerpetual property value. The isPerpetual property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsPerpetual() {
        return this.isPerpetual;
    }
    /**
     * Gets the isSalableOnly property value. The isSalableOnly property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsSalableOnly() {
        return this.isSalableOnly;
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
     * Gets the owner property value. The owner property
     * @return a {@link GetSubscriptionListSchemaDataOwner}
     */
    @jakarta.annotation.Nullable
    public GetSubscriptionListSchemaDataOwner getOwner() {
        return this.owner;
    }
    /**
     * Gets the ownerId property value. The ownerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOwnerId() {
        return this.ownerId;
    }
    /**
     * Gets the startDate property value. The startDate property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStartDate() {
        return this.startDate;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStatus() {
        return this.status;
    }
    /**
     * Gets the stripeSubscriptionId property value. The stripeSubscriptionId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStripeSubscriptionId() {
        return this.stripeSubscriptionId;
    }
    /**
     * Gets the subscriptionPlans property value. The subscriptionPlans property
     * @return a {@link GetSubscriptionListSchemaDataSubscriptionPlansLi}
     */
    @jakarta.annotation.Nullable
    public GetSubscriptionListSchemaDataSubscriptionPlansLi getSubscriptionPlans() {
        return this.subscriptionPlans;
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
        writer.writeBooleanValue("cancelAtPeriodEnd", this.getCancelAtPeriodEnd());
        writer.writeStringValue("cancelledAt", this.getCancelledAt());
        writer.writeStringValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("currencyShortCode", this.getCurrencyShortCode());
        writer.writeStringValue("customerId", this.getCustomerId());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("interval", this.getInterval());
        writer.writeIntegerValue("intervalCount", this.getIntervalCount());
        writer.writeBooleanValue("isPerpetual", this.getIsPerpetual());
        writer.writeBooleanValue("isSalableOnly", this.getIsSalableOnly());
        writer.writeStringValue("organisation", this.getOrganisation());
        writer.writeObjectValue("owner", this.getOwner());
        writer.writeStringValue("ownerId", this.getOwnerId());
        writer.writeStringValue("startDate", this.getStartDate());
        writer.writeStringValue("status", this.getStatus());
        writer.writeStringValue("stripeSubscriptionId", this.getStripeSubscriptionId());
        writer.writeObjectValue("subscriptionPlans", this.getSubscriptionPlans());
        writer.writeStringValue("updatedAt", this.getUpdatedAt());
    }
    /**
     * Sets the cancelAtPeriodEnd property value. The cancelAtPeriodEnd property
     * @param value Value to set for the cancelAtPeriodEnd property.
     */
    public void setCancelAtPeriodEnd(@jakarta.annotation.Nullable final Boolean value) {
        this.cancelAtPeriodEnd = value;
    }
    /**
     * Sets the cancelledAt property value. The cancelledAt property
     * @param value Value to set for the cancelledAt property.
     */
    public void setCancelledAt(@jakarta.annotation.Nullable final String value) {
        this.cancelledAt = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final String value) {
        this.createdAt = value;
    }
    /**
     * Sets the currencyShortCode property value. The currencyShortCode property
     * @param value Value to set for the currencyShortCode property.
     */
    public void setCurrencyShortCode(@jakarta.annotation.Nullable final String value) {
        this.currencyShortCode = value;
    }
    /**
     * Sets the customerId property value. The customerId property
     * @param value Value to set for the customerId property.
     */
    public void setCustomerId(@jakarta.annotation.Nullable final String value) {
        this.customerId = value;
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
     * Sets the isPerpetual property value. The isPerpetual property
     * @param value Value to set for the isPerpetual property.
     */
    public void setIsPerpetual(@jakarta.annotation.Nullable final Boolean value) {
        this.isPerpetual = value;
    }
    /**
     * Sets the isSalableOnly property value. The isSalableOnly property
     * @param value Value to set for the isSalableOnly property.
     */
    public void setIsSalableOnly(@jakarta.annotation.Nullable final Boolean value) {
        this.isSalableOnly = value;
    }
    /**
     * Sets the organisation property value. The organisation property
     * @param value Value to set for the organisation property.
     */
    public void setOrganisation(@jakarta.annotation.Nullable final String value) {
        this.organisation = value;
    }
    /**
     * Sets the owner property value. The owner property
     * @param value Value to set for the owner property.
     */
    public void setOwner(@jakarta.annotation.Nullable final GetSubscriptionListSchemaDataOwner value) {
        this.owner = value;
    }
    /**
     * Sets the ownerId property value. The ownerId property
     * @param value Value to set for the ownerId property.
     */
    public void setOwnerId(@jakarta.annotation.Nullable final String value) {
        this.ownerId = value;
    }
    /**
     * Sets the startDate property value. The startDate property
     * @param value Value to set for the startDate property.
     */
    public void setStartDate(@jakarta.annotation.Nullable final String value) {
        this.startDate = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final String value) {
        this.status = value;
    }
    /**
     * Sets the stripeSubscriptionId property value. The stripeSubscriptionId property
     * @param value Value to set for the stripeSubscriptionId property.
     */
    public void setStripeSubscriptionId(@jakarta.annotation.Nullable final String value) {
        this.stripeSubscriptionId = value;
    }
    /**
     * Sets the subscriptionPlans property value. The subscriptionPlans property
     * @param value Value to set for the subscriptionPlans property.
     */
    public void setSubscriptionPlans(@jakarta.annotation.Nullable final GetSubscriptionListSchemaDataSubscriptionPlansLi value) {
        this.subscriptionPlans = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final String value) {
        this.updatedAt = value;
    }
}
