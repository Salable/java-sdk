package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class GetPlanDetailSchemaData implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The archivedAt property
     */
    private String archivedAt;
    /**
     * The createdAt property
     */
    private String createdAt;
    /**
     * The entitlements property
     */
    private GetPlanDetailSchemaDataEntitlementsList entitlements;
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
    private GetPlanDetailSchemaDataLineItemsList lineItems;
    /**
     * The name property
     */
    private String name;
    /**
     * The organisation property
     */
    private String organisation;
    /**
     * The product property
     */
    private DataProduct product;
    /**
     * The productId property
     */
    private String productId;
    /**
     * The subscriptionPlans property
     */
    private SubscriptionPlansList subscriptionPlans;
    /**
     * The tierTag property
     */
    private DataTierTag tierTag;
    /**
     * The tierTagId property
     */
    private String tierTagId;
    /**
     * The trialPeriodDays property
     */
    private Integer trialPeriodDays;
    /**
     * The updatedAt property
     */
    private String updatedAt;
    /**
     * Instantiates a new {@link GetPlanDetailSchemaData} and sets the default values.
     */
    public GetPlanDetailSchemaData() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link GetPlanDetailSchemaData}
     */
    @jakarta.annotation.Nonnull
    public static GetPlanDetailSchemaData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new GetPlanDetailSchemaData();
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
     * Gets the entitlements property value. The entitlements property
     * @return a {@link GetPlanDetailSchemaDataEntitlementsList}
     */
    @jakarta.annotation.Nullable
    public GetPlanDetailSchemaDataEntitlementsList getEntitlements() {
        return this.entitlements;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(16);
        deserializerMap.put("archivedAt", (n) -> { this.setArchivedAt(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getStringValue()); });
        deserializerMap.put("entitlements", (n) -> { this.setEntitlements(n.getObjectValue(GetPlanDetailSchemaDataEntitlementsList::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("isActive", (n) -> { this.setIsActive(n.getBooleanValue()); });
        deserializerMap.put("isPerpetual", (n) -> { this.setIsPerpetual(n.getBooleanValue()); });
        deserializerMap.put("lineItems", (n) -> { this.setLineItems(n.getObjectValue(GetPlanDetailSchemaDataLineItemsList::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("organisation", (n) -> { this.setOrganisation(n.getStringValue()); });
        deserializerMap.put("product", (n) -> { this.setProduct(n.getObjectValue(DataProduct::createFromDiscriminatorValue)); });
        deserializerMap.put("productId", (n) -> { this.setProductId(n.getStringValue()); });
        deserializerMap.put("subscriptionPlans", (n) -> { this.setSubscriptionPlans(n.getObjectValue(SubscriptionPlansList::createFromDiscriminatorValue)); });
        deserializerMap.put("tierTag", (n) -> { this.setTierTag(n.getObjectValue(DataTierTag::createFromDiscriminatorValue)); });
        deserializerMap.put("tierTagId", (n) -> { this.setTierTagId(n.getStringValue()); });
        deserializerMap.put("trialPeriodDays", (n) -> { this.setTrialPeriodDays(n.getIntegerValue()); });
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
     * @return a {@link GetPlanDetailSchemaDataLineItemsList}
     */
    @jakarta.annotation.Nullable
    public GetPlanDetailSchemaDataLineItemsList getLineItems() {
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
     * Gets the organisation property value. The organisation property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOrganisation() {
        return this.organisation;
    }
    /**
     * Gets the product property value. The product property
     * @return a {@link DataProduct}
     */
    @jakarta.annotation.Nullable
    public DataProduct getProduct() {
        return this.product;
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
     * Gets the subscriptionPlans property value. The subscriptionPlans property
     * @return a {@link SubscriptionPlansList}
     */
    @jakarta.annotation.Nullable
    public SubscriptionPlansList getSubscriptionPlans() {
        return this.subscriptionPlans;
    }
    /**
     * Gets the tierTag property value. The tierTag property
     * @return a {@link DataTierTag}
     */
    @jakarta.annotation.Nullable
    public DataTierTag getTierTag() {
        return this.tierTag;
    }
    /**
     * Gets the tierTagId property value. The tierTagId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTierTagId() {
        return this.tierTagId;
    }
    /**
     * Gets the trialPeriodDays property value. The trialPeriodDays property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getTrialPeriodDays() {
        return this.trialPeriodDays;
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
        writer.writeObjectValue("entitlements", this.getEntitlements());
        writer.writeStringValue("id", this.getId());
        writer.writeBooleanValue("isActive", this.getIsActive());
        writer.writeBooleanValue("isPerpetual", this.getIsPerpetual());
        writer.writeObjectValue("lineItems", this.getLineItems());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("organisation", this.getOrganisation());
        writer.writeObjectValue("product", this.getProduct());
        writer.writeStringValue("productId", this.getProductId());
        writer.writeObjectValue("subscriptionPlans", this.getSubscriptionPlans());
        writer.writeObjectValue("tierTag", this.getTierTag());
        writer.writeStringValue("tierTagId", this.getTierTagId());
        writer.writeIntegerValue("trialPeriodDays", this.getTrialPeriodDays());
        writer.writeStringValue("updatedAt", this.getUpdatedAt());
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
     * Sets the entitlements property value. The entitlements property
     * @param value Value to set for the entitlements property.
     */
    public void setEntitlements(@jakarta.annotation.Nullable final GetPlanDetailSchemaDataEntitlementsList value) {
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
    public void setLineItems(@jakarta.annotation.Nullable final GetPlanDetailSchemaDataLineItemsList value) {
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
     * Sets the organisation property value. The organisation property
     * @param value Value to set for the organisation property.
     */
    public void setOrganisation(@jakarta.annotation.Nullable final String value) {
        this.organisation = value;
    }
    /**
     * Sets the product property value. The product property
     * @param value Value to set for the product property.
     */
    public void setProduct(@jakarta.annotation.Nullable final DataProduct value) {
        this.product = value;
    }
    /**
     * Sets the productId property value. The productId property
     * @param value Value to set for the productId property.
     */
    public void setProductId(@jakarta.annotation.Nullable final String value) {
        this.productId = value;
    }
    /**
     * Sets the subscriptionPlans property value. The subscriptionPlans property
     * @param value Value to set for the subscriptionPlans property.
     */
    public void setSubscriptionPlans(@jakarta.annotation.Nullable final SubscriptionPlansList value) {
        this.subscriptionPlans = value;
    }
    /**
     * Sets the tierTag property value. The tierTag property
     * @param value Value to set for the tierTag property.
     */
    public void setTierTag(@jakarta.annotation.Nullable final DataTierTag value) {
        this.tierTag = value;
    }
    /**
     * Sets the tierTagId property value. The tierTagId property
     * @param value Value to set for the tierTagId property.
     */
    public void setTierTagId(@jakarta.annotation.Nullable final String value) {
        this.tierTagId = value;
    }
    /**
     * Sets the trialPeriodDays property value. The trialPeriodDays property
     * @param value Value to set for the trialPeriodDays property.
     */
    public void setTrialPeriodDays(@jakarta.annotation.Nullable final Integer value) {
        this.trialPeriodDays = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final String value) {
        this.updatedAt = value;
    }
}
