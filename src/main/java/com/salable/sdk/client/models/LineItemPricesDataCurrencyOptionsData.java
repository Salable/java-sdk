package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class LineItemPricesDataCurrencyOptionsData implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private String createdAt;
    /**
     * The currency property
     */
    private String currency;
    /**
     * The id property
     */
    private String id;
    /**
     * The isDefault property
     */
    private Boolean isDefault;
    /**
     * The organisation property
     */
    private String organisation;
    /**
     * The priceId property
     */
    private String priceId;
    /**
     * The tiers property
     */
    private GetSubscriptionPlanLineItemSchemaDataLineItemPri tiers;
    /**
     * The unitAmount property
     */
    private Double unitAmount;
    /**
     * The updatedAt property
     */
    private String updatedAt;
    /**
     * Instantiates a new {@link LineItemPricesDataCurrencyOptionsData} and sets the default values.
     */
    public LineItemPricesDataCurrencyOptionsData() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link LineItemPricesDataCurrencyOptionsData}
     */
    @jakarta.annotation.Nonnull
    public static LineItemPricesDataCurrencyOptionsData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new LineItemPricesDataCurrencyOptionsData();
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
     * Gets the currency property value. The currency property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCurrency() {
        return this.currency;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getStringValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("isDefault", (n) -> { this.setIsDefault(n.getBooleanValue()); });
        deserializerMap.put("organisation", (n) -> { this.setOrganisation(n.getStringValue()); });
        deserializerMap.put("priceId", (n) -> { this.setPriceId(n.getStringValue()); });
        deserializerMap.put("tiers", (n) -> { this.setTiers(n.getObjectValue(GetSubscriptionPlanLineItemSchemaDataLineItemPri::createFromDiscriminatorValue)); });
        deserializerMap.put("unitAmount", (n) -> { this.setUnitAmount(n.getDoubleValue()); });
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
     * Gets the isDefault property value. The isDefault property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsDefault() {
        return this.isDefault;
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
     * Gets the priceId property value. The priceId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPriceId() {
        return this.priceId;
    }
    /**
     * Gets the tiers property value. The tiers property
     * @return a {@link GetSubscriptionPlanLineItemSchemaDataLineItemPri}
     */
    @jakarta.annotation.Nullable
    public GetSubscriptionPlanLineItemSchemaDataLineItemPri getTiers() {
        return this.tiers;
    }
    /**
     * Gets the unitAmount property value. The unitAmount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getUnitAmount() {
        return this.unitAmount;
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
        writer.writeStringValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeStringValue("id", this.getId());
        writer.writeBooleanValue("isDefault", this.getIsDefault());
        writer.writeStringValue("organisation", this.getOrganisation());
        writer.writeStringValue("priceId", this.getPriceId());
        writer.writeObjectValue("tiers", this.getTiers());
        writer.writeDoubleValue("unitAmount", this.getUnitAmount());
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
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final String value) {
        this.createdAt = value;
    }
    /**
     * Sets the currency property value. The currency property
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.currency = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the isDefault property value. The isDefault property
     * @param value Value to set for the isDefault property.
     */
    public void setIsDefault(@jakarta.annotation.Nullable final Boolean value) {
        this.isDefault = value;
    }
    /**
     * Sets the organisation property value. The organisation property
     * @param value Value to set for the organisation property.
     */
    public void setOrganisation(@jakarta.annotation.Nullable final String value) {
        this.organisation = value;
    }
    /**
     * Sets the priceId property value. The priceId property
     * @param value Value to set for the priceId property.
     */
    public void setPriceId(@jakarta.annotation.Nullable final String value) {
        this.priceId = value;
    }
    /**
     * Sets the tiers property value. The tiers property
     * @param value Value to set for the tiers property.
     */
    public void setTiers(@jakarta.annotation.Nullable final GetSubscriptionPlanLineItemSchemaDataLineItemPri value) {
        this.tiers = value;
    }
    /**
     * Sets the unitAmount property value. The unitAmount property
     * @param value Value to set for the unitAmount property.
     */
    public void setUnitAmount(@jakarta.annotation.Nullable final Double value) {
        this.unitAmount = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final String value) {
        this.updatedAt = value;
    }
}
