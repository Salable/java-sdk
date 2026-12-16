package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class GetSubscriptionPlanLineItemSchemaData implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private String createdAt;
    /**
     * The expiryDate property
     */
    private String expiryDate;
    /**
     * The id property
     */
    private String id;
    /**
     * The lineItem property
     */
    private GetSubscriptionPlanLineItemSchemaDataLineItem lineItem;
    /**
     * The lineItemStripeProductId property
     */
    private String lineItemStripeProductId;
    /**
     * The organisation property
     */
    private String organisation;
    /**
     * The quantity property
     */
    private Integer quantity;
    /**
     * The stripePriceId property
     */
    private String stripePriceId;
    /**
     * The stripeSubscriptionItemId property
     */
    private String stripeSubscriptionItemId;
    /**
     * The subscriptionPlan property
     */
    private SubscriptionPlan subscriptionPlan;
    /**
     * The subscriptionPlanId property
     */
    private String subscriptionPlanId;
    /**
     * The type property
     */
    private UntypedNode type;
    /**
     * The updatedAt property
     */
    private String updatedAt;
    /**
     * The usageId property
     */
    private String usageId;
    /**
     * Instantiates a new {@link GetSubscriptionPlanLineItemSchemaData} and sets the default values.
     */
    public GetSubscriptionPlanLineItemSchemaData() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link GetSubscriptionPlanLineItemSchemaData}
     */
    @jakarta.annotation.Nonnull
    public static GetSubscriptionPlanLineItemSchemaData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new GetSubscriptionPlanLineItemSchemaData();
    }
    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return a {@link Map<String, Object>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, Object> getAdditionalData() {
        return this.additionalData;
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
     * Gets the expiryDate property value. The expiryDate property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExpiryDate() {
        return this.expiryDate;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(14);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getStringValue()); });
        deserializerMap.put("expiryDate", (n) -> { this.setExpiryDate(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("lineItem", (n) -> { this.setLineItem(n.getObjectValue(GetSubscriptionPlanLineItemSchemaDataLineItem::createFromDiscriminatorValue)); });
        deserializerMap.put("lineItemStripeProductId", (n) -> { this.setLineItemStripeProductId(n.getStringValue()); });
        deserializerMap.put("organisation", (n) -> { this.setOrganisation(n.getStringValue()); });
        deserializerMap.put("quantity", (n) -> { this.setQuantity(n.getIntegerValue()); });
        deserializerMap.put("stripePriceId", (n) -> { this.setStripePriceId(n.getStringValue()); });
        deserializerMap.put("stripeSubscriptionItemId", (n) -> { this.setStripeSubscriptionItemId(n.getStringValue()); });
        deserializerMap.put("subscriptionPlan", (n) -> { this.setSubscriptionPlan(n.getObjectValue(SubscriptionPlan::createFromDiscriminatorValue)); });
        deserializerMap.put("subscriptionPlanId", (n) -> { this.setSubscriptionPlanId(n.getStringValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getStringValue()); });
        deserializerMap.put("usageId", (n) -> { this.setUsageId(n.getStringValue()); });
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
     * Gets the lineItem property value. The lineItem property
     * @return a {@link GetSubscriptionPlanLineItemSchemaDataLineItem}
     */
    @jakarta.annotation.Nullable
    public GetSubscriptionPlanLineItemSchemaDataLineItem getLineItem() {
        return this.lineItem;
    }
    /**
     * Gets the lineItemStripeProductId property value. The lineItemStripeProductId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLineItemStripeProductId() {
        return this.lineItemStripeProductId;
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
     * Gets the quantity property value. The quantity property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getQuantity() {
        return this.quantity;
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
     * Gets the stripeSubscriptionItemId property value. The stripeSubscriptionItemId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStripeSubscriptionItemId() {
        return this.stripeSubscriptionItemId;
    }
    /**
     * Gets the subscriptionPlan property value. The subscriptionPlan property
     * @return a {@link SubscriptionPlan}
     */
    @jakarta.annotation.Nullable
    public SubscriptionPlan getSubscriptionPlan() {
        return this.subscriptionPlan;
    }
    /**
     * Gets the subscriptionPlanId property value. The subscriptionPlanId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSubscriptionPlanId() {
        return this.subscriptionPlanId;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getType() {
        return this.type;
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
     * Gets the usageId property value. The usageId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUsageId() {
        return this.usageId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("expiryDate", this.getExpiryDate());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("lineItem", this.getLineItem());
        writer.writeStringValue("lineItemStripeProductId", this.getLineItemStripeProductId());
        writer.writeStringValue("organisation", this.getOrganisation());
        writer.writeIntegerValue("quantity", this.getQuantity());
        writer.writeStringValue("stripePriceId", this.getStripePriceId());
        writer.writeStringValue("stripeSubscriptionItemId", this.getStripeSubscriptionItemId());
        writer.writeObjectValue("subscriptionPlan", this.getSubscriptionPlan());
        writer.writeStringValue("subscriptionPlanId", this.getSubscriptionPlanId());
        writer.writeObjectValue("type", this.getType());
        writer.writeStringValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("usageId", this.getUsageId());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final String value) {
        this.createdAt = value;
    }
    /**
     * Sets the expiryDate property value. The expiryDate property
     * @param value Value to set for the expiryDate property.
     */
    public void setExpiryDate(@jakarta.annotation.Nullable final String value) {
        this.expiryDate = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the lineItem property value. The lineItem property
     * @param value Value to set for the lineItem property.
     */
    public void setLineItem(@jakarta.annotation.Nullable final GetSubscriptionPlanLineItemSchemaDataLineItem value) {
        this.lineItem = value;
    }
    /**
     * Sets the lineItemStripeProductId property value. The lineItemStripeProductId property
     * @param value Value to set for the lineItemStripeProductId property.
     */
    public void setLineItemStripeProductId(@jakarta.annotation.Nullable final String value) {
        this.lineItemStripeProductId = value;
    }
    /**
     * Sets the organisation property value. The organisation property
     * @param value Value to set for the organisation property.
     */
    public void setOrganisation(@jakarta.annotation.Nullable final String value) {
        this.organisation = value;
    }
    /**
     * Sets the quantity property value. The quantity property
     * @param value Value to set for the quantity property.
     */
    public void setQuantity(@jakarta.annotation.Nullable final Integer value) {
        this.quantity = value;
    }
    /**
     * Sets the stripePriceId property value. The stripePriceId property
     * @param value Value to set for the stripePriceId property.
     */
    public void setStripePriceId(@jakarta.annotation.Nullable final String value) {
        this.stripePriceId = value;
    }
    /**
     * Sets the stripeSubscriptionItemId property value. The stripeSubscriptionItemId property
     * @param value Value to set for the stripeSubscriptionItemId property.
     */
    public void setStripeSubscriptionItemId(@jakarta.annotation.Nullable final String value) {
        this.stripeSubscriptionItemId = value;
    }
    /**
     * Sets the subscriptionPlan property value. The subscriptionPlan property
     * @param value Value to set for the subscriptionPlan property.
     */
    public void setSubscriptionPlan(@jakarta.annotation.Nullable final SubscriptionPlan value) {
        this.subscriptionPlan = value;
    }
    /**
     * Sets the subscriptionPlanId property value. The subscriptionPlanId property
     * @param value Value to set for the subscriptionPlanId property.
     */
    public void setSubscriptionPlanId(@jakarta.annotation.Nullable final String value) {
        this.subscriptionPlanId = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final UntypedNode value) {
        this.type = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final String value) {
        this.updatedAt = value;
    }
    /**
     * Sets the usageId property value. The usageId property
     * @param value Value to set for the usageId property.
     */
    public void setUsageId(@jakarta.annotation.Nullable final String value) {
        this.usageId = value;
    }
}
