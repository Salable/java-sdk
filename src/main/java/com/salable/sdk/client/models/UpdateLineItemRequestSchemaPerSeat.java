package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class UpdateLineItemRequestSchemaPerSeat implements Parsable {
    /**
     * The allowChangingQuantity property
     */
    private Boolean allowChangingQuantity;
    /**
     * The billingScheme property
     */
    private UpdateLineItemRequestSchemaPerSeatBillingScheme billingScheme;
    /**
     * The intervalType property
     */
    private UpdateLineItemRequestSchemaPerSeatIntervalType intervalType;
    /**
     * The isActive property
     */
    private Boolean isActive;
    /**
     * The isUnlimited property
     */
    private Boolean isUnlimited;
    /**
     * The maxQuantity property
     */
    private Integer maxQuantity;
    /**
     * The meterSlug property
     */
    private UntypedNode meterSlug;
    /**
     * The minQuantity property
     */
    private Integer minQuantity;
    /**
     * The name property
     */
    private String name;
    /**
     * The nickname property
     */
    private String nickname;
    /**
     * The priceType property
     */
    private String priceType;
    /**
     * The slug property
     */
    private String slug;
    /**
     * The tiersMode property
     */
    private UpdateLineItemRequestSchemaPerSeatTiersMode tiersMode;
    /**
     * The tokenExpiryDays property
     */
    private UntypedNode tokenExpiryDays;
    /**
     * The tokenQuantity property
     */
    private UntypedNode tokenQuantity;
    /**
     * The tokenResetBehaviour property
     */
    private UntypedNode tokenResetBehaviour;
    /**
     * The tokenSlug property
     */
    private UntypedNode tokenSlug;
    /**
     * The unitLabel property
     */
    private UntypedNode unitLabel;
    /**
     * Instantiates a new {@link UpdateLineItemRequestSchemaPerSeat} and sets the default values.
     */
    public UpdateLineItemRequestSchemaPerSeat() {
        this.setAllowChangingQuantity(false);
        this.setIsActive(true);
        this.setIsUnlimited(false);
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link UpdateLineItemRequestSchemaPerSeat}
     */
    @jakarta.annotation.Nonnull
    public static UpdateLineItemRequestSchemaPerSeat createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new UpdateLineItemRequestSchemaPerSeat();
    }
    /**
     * Gets the allowChangingQuantity property value. The allowChangingQuantity property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAllowChangingQuantity() {
        return this.allowChangingQuantity;
    }
    /**
     * Gets the billingScheme property value. The billingScheme property
     * @return a {@link UpdateLineItemRequestSchemaPerSeatBillingScheme}
     */
    @jakarta.annotation.Nullable
    public UpdateLineItemRequestSchemaPerSeatBillingScheme getBillingScheme() {
        return this.billingScheme;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(18);
        deserializerMap.put("allowChangingQuantity", (n) -> { this.setAllowChangingQuantity(n.getBooleanValue()); });
        deserializerMap.put("billingScheme", (n) -> { this.setBillingScheme(n.getEnumValue(UpdateLineItemRequestSchemaPerSeatBillingScheme::forValue)); });
        deserializerMap.put("intervalType", (n) -> { this.setIntervalType(n.getEnumValue(UpdateLineItemRequestSchemaPerSeatIntervalType::forValue)); });
        deserializerMap.put("isActive", (n) -> { this.setIsActive(n.getBooleanValue()); });
        deserializerMap.put("isUnlimited", (n) -> { this.setIsUnlimited(n.getBooleanValue()); });
        deserializerMap.put("maxQuantity", (n) -> { this.setMaxQuantity(n.getIntegerValue()); });
        deserializerMap.put("meterSlug", (n) -> { this.setMeterSlug(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("minQuantity", (n) -> { this.setMinQuantity(n.getIntegerValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("nickname", (n) -> { this.setNickname(n.getStringValue()); });
        deserializerMap.put("priceType", (n) -> { this.setPriceType(n.getStringValue()); });
        deserializerMap.put("slug", (n) -> { this.setSlug(n.getStringValue()); });
        deserializerMap.put("tiersMode", (n) -> { this.setTiersMode(n.getObjectValue(UpdateLineItemRequestSchemaPerSeatTiersMode::createFromDiscriminatorValue)); });
        deserializerMap.put("tokenExpiryDays", (n) -> { this.setTokenExpiryDays(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("tokenQuantity", (n) -> { this.setTokenQuantity(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("tokenResetBehaviour", (n) -> { this.setTokenResetBehaviour(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("tokenSlug", (n) -> { this.setTokenSlug(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("unitLabel", (n) -> { this.setUnitLabel(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the intervalType property value. The intervalType property
     * @return a {@link UpdateLineItemRequestSchemaPerSeatIntervalType}
     */
    @jakarta.annotation.Nullable
    public UpdateLineItemRequestSchemaPerSeatIntervalType getIntervalType() {
        return this.intervalType;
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
     * Gets the isUnlimited property value. The isUnlimited property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsUnlimited() {
        return this.isUnlimited;
    }
    /**
     * Gets the maxQuantity property value. The maxQuantity property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMaxQuantity() {
        return this.maxQuantity;
    }
    /**
     * Gets the meterSlug property value. The meterSlug property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getMeterSlug() {
        return this.meterSlug;
    }
    /**
     * Gets the minQuantity property value. The minQuantity property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getMinQuantity() {
        return this.minQuantity;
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
     * Gets the nickname property value. The nickname property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNickname() {
        return this.nickname;
    }
    /**
     * Gets the priceType property value. The priceType property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPriceType() {
        return this.priceType;
    }
    /**
     * Gets the slug property value. The slug property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSlug() {
        return this.slug;
    }
    /**
     * Gets the tiersMode property value. The tiersMode property
     * @return a {@link UpdateLineItemRequestSchemaPerSeatTiersMode}
     */
    @jakarta.annotation.Nullable
    public UpdateLineItemRequestSchemaPerSeatTiersMode getTiersMode() {
        return this.tiersMode;
    }
    /**
     * Gets the tokenExpiryDays property value. The tokenExpiryDays property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getTokenExpiryDays() {
        return this.tokenExpiryDays;
    }
    /**
     * Gets the tokenQuantity property value. The tokenQuantity property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getTokenQuantity() {
        return this.tokenQuantity;
    }
    /**
     * Gets the tokenResetBehaviour property value. The tokenResetBehaviour property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getTokenResetBehaviour() {
        return this.tokenResetBehaviour;
    }
    /**
     * Gets the tokenSlug property value. The tokenSlug property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getTokenSlug() {
        return this.tokenSlug;
    }
    /**
     * Gets the unitLabel property value. The unitLabel property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getUnitLabel() {
        return this.unitLabel;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("allowChangingQuantity", this.getAllowChangingQuantity());
        writer.writeEnumValue("billingScheme", this.getBillingScheme());
        writer.writeEnumValue("intervalType", this.getIntervalType());
        writer.writeBooleanValue("isActive", this.getIsActive());
        writer.writeBooleanValue("isUnlimited", this.getIsUnlimited());
        writer.writeIntegerValue("maxQuantity", this.getMaxQuantity());
        writer.writeObjectValue("meterSlug", this.getMeterSlug());
        writer.writeIntegerValue("minQuantity", this.getMinQuantity());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("nickname", this.getNickname());
        writer.writeStringValue("priceType", this.getPriceType());
        writer.writeStringValue("slug", this.getSlug());
        writer.writeObjectValue("tiersMode", this.getTiersMode());
        writer.writeObjectValue("tokenExpiryDays", this.getTokenExpiryDays());
        writer.writeObjectValue("tokenQuantity", this.getTokenQuantity());
        writer.writeObjectValue("tokenResetBehaviour", this.getTokenResetBehaviour());
        writer.writeObjectValue("tokenSlug", this.getTokenSlug());
        writer.writeObjectValue("unitLabel", this.getUnitLabel());
    }
    /**
     * Sets the allowChangingQuantity property value. The allowChangingQuantity property
     * @param value Value to set for the allowChangingQuantity property.
     */
    public void setAllowChangingQuantity(@jakarta.annotation.Nullable final Boolean value) {
        this.allowChangingQuantity = value;
    }
    /**
     * Sets the billingScheme property value. The billingScheme property
     * @param value Value to set for the billingScheme property.
     */
    public void setBillingScheme(@jakarta.annotation.Nullable final UpdateLineItemRequestSchemaPerSeatBillingScheme value) {
        this.billingScheme = value;
    }
    /**
     * Sets the intervalType property value. The intervalType property
     * @param value Value to set for the intervalType property.
     */
    public void setIntervalType(@jakarta.annotation.Nullable final UpdateLineItemRequestSchemaPerSeatIntervalType value) {
        this.intervalType = value;
    }
    /**
     * Sets the isActive property value. The isActive property
     * @param value Value to set for the isActive property.
     */
    public void setIsActive(@jakarta.annotation.Nullable final Boolean value) {
        this.isActive = value;
    }
    /**
     * Sets the isUnlimited property value. The isUnlimited property
     * @param value Value to set for the isUnlimited property.
     */
    public void setIsUnlimited(@jakarta.annotation.Nullable final Boolean value) {
        this.isUnlimited = value;
    }
    /**
     * Sets the maxQuantity property value. The maxQuantity property
     * @param value Value to set for the maxQuantity property.
     */
    public void setMaxQuantity(@jakarta.annotation.Nullable final Integer value) {
        this.maxQuantity = value;
    }
    /**
     * Sets the meterSlug property value. The meterSlug property
     * @param value Value to set for the meterSlug property.
     */
    public void setMeterSlug(@jakarta.annotation.Nullable final UntypedNode value) {
        this.meterSlug = value;
    }
    /**
     * Sets the minQuantity property value. The minQuantity property
     * @param value Value to set for the minQuantity property.
     */
    public void setMinQuantity(@jakarta.annotation.Nullable final Integer value) {
        this.minQuantity = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the nickname property value. The nickname property
     * @param value Value to set for the nickname property.
     */
    public void setNickname(@jakarta.annotation.Nullable final String value) {
        this.nickname = value;
    }
    /**
     * Sets the priceType property value. The priceType property
     * @param value Value to set for the priceType property.
     */
    public void setPriceType(@jakarta.annotation.Nullable final String value) {
        this.priceType = value;
    }
    /**
     * Sets the slug property value. The slug property
     * @param value Value to set for the slug property.
     */
    public void setSlug(@jakarta.annotation.Nullable final String value) {
        this.slug = value;
    }
    /**
     * Sets the tiersMode property value. The tiersMode property
     * @param value Value to set for the tiersMode property.
     */
    public void setTiersMode(@jakarta.annotation.Nullable final UpdateLineItemRequestSchemaPerSeatTiersMode value) {
        this.tiersMode = value;
    }
    /**
     * Sets the tokenExpiryDays property value. The tokenExpiryDays property
     * @param value Value to set for the tokenExpiryDays property.
     */
    public void setTokenExpiryDays(@jakarta.annotation.Nullable final UntypedNode value) {
        this.tokenExpiryDays = value;
    }
    /**
     * Sets the tokenQuantity property value. The tokenQuantity property
     * @param value Value to set for the tokenQuantity property.
     */
    public void setTokenQuantity(@jakarta.annotation.Nullable final UntypedNode value) {
        this.tokenQuantity = value;
    }
    /**
     * Sets the tokenResetBehaviour property value. The tokenResetBehaviour property
     * @param value Value to set for the tokenResetBehaviour property.
     */
    public void setTokenResetBehaviour(@jakarta.annotation.Nullable final UntypedNode value) {
        this.tokenResetBehaviour = value;
    }
    /**
     * Sets the tokenSlug property value. The tokenSlug property
     * @param value Value to set for the tokenSlug property.
     */
    public void setTokenSlug(@jakarta.annotation.Nullable final UntypedNode value) {
        this.tokenSlug = value;
    }
    /**
     * Sets the unitLabel property value. The unitLabel property
     * @param value Value to set for the unitLabel property.
     */
    public void setUnitLabel(@jakarta.annotation.Nullable final UntypedNode value) {
        this.unitLabel = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link UpdateLineItemRequestSchemaPerSeatTiersModeMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class UpdateLineItemRequestSchemaPerSeatTiersMode implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link UpdateLineItemRequestSchemaPerSeatTiersModeMember1}
         */
        private UpdateLineItemRequestSchemaPerSeatTiersModeMember1 updateLineItemRequestSchemaPerSeatTiersModeMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link UpdateLineItemRequestSchemaPerSeatTiersMode}
         */
        @jakarta.annotation.Nonnull
        public static UpdateLineItemRequestSchemaPerSeatTiersMode createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final UpdateLineItemRequestSchemaPerSeatTiersMode result = new UpdateLineItemRequestSchemaPerSeatTiersMode();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setUpdateLineItemRequestSchemaPerSeatTiersModeMember1(new UpdateLineItemRequestSchemaPerSeatTiersModeMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getUpdateLineItemRequestSchemaPerSeatTiersModeMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getUpdateLineItemRequestSchemaPerSeatTiersModeMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Gets the UpdateLineItemRequestSchemaPerSeat_tiersModeMember1 property value. Composed type representation for type {@link UpdateLineItemRequestSchemaPerSeatTiersModeMember1}
         * @return a {@link UpdateLineItemRequestSchemaPerSeatTiersModeMember1}
         */
        @jakarta.annotation.Nullable
        public UpdateLineItemRequestSchemaPerSeatTiersModeMember1 getUpdateLineItemRequestSchemaPerSeatTiersModeMember1() {
            return this.updateLineItemRequestSchemaPerSeatTiersModeMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getUpdateLineItemRequestSchemaPerSeatTiersModeMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the UpdateLineItemRequestSchemaPerSeat_tiersModeMember1 property value. Composed type representation for type {@link UpdateLineItemRequestSchemaPerSeatTiersModeMember1}
         * @param value Value to set for the UpdateLineItemRequestSchemaPerSeat_tiersModeMember1 property.
         */
        public void setUpdateLineItemRequestSchemaPerSeatTiersModeMember1(@jakarta.annotation.Nullable final UpdateLineItemRequestSchemaPerSeatTiersModeMember1 value) {
            this.updateLineItemRequestSchemaPerSeatTiersModeMember1 = value;
        }
    }
}
