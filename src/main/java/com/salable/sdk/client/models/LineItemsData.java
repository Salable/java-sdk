package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class LineItemsData implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The allowChangingQuantity property
     */
    private Boolean allowChangingQuantity;
    /**
     * The archivedAt property
     */
    private String archivedAt;
    /**
     * The billingScheme property
     */
    private UntypedNode billingScheme;
    /**
     * The createdAt property
     */
    private String createdAt;
    /**
     * Whether this line item has been purchased and has associated subscriptions/receipts.
     */
    private Boolean hasBeenPurchased;
    /**
     * The id property
     */
    private String id;
    /**
     * The intervalType property
     */
    private UntypedNode intervalType;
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
     * The meter property
     */
    private Meter meter;
    /**
     * The meterId property
     */
    private String meterId;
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
     * The organisation property
     */
    private String organisation;
    /**
     * The planId property
     */
    private String planId;
    /**
     * The prices property
     */
    private PricesList prices;
    /**
     * The priceType property
     */
    private LineItemsDataPriceType priceType;
    /**
     * The slug property
     */
    private String slug;
    /**
     * The stripeProductId property
     */
    private String stripeProductId;
    /**
     * The tiersMode property
     */
    private UntypedNode tiersMode;
    /**
     * The token property
     */
    private Token token;
    /**
     * The tokenExpiryDays property
     */
    private Integer tokenExpiryDays;
    /**
     * The tokenId property
     */
    private String tokenId;
    /**
     * The tokenQuantity property
     */
    private Integer tokenQuantity;
    /**
     * The tokenResetBehaviour property
     */
    private UntypedNode tokenResetBehaviour;
    /**
     * The unitLabel property
     */
    private String unitLabel;
    /**
     * The updatedAt property
     */
    private String updatedAt;
    /**
     * Instantiates a new {@link LineItemsData} and sets the default values.
     */
    public LineItemsData() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link LineItemsData}
     */
    @jakarta.annotation.Nonnull
    public static LineItemsData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new LineItemsData();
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
     * Gets the allowChangingQuantity property value. The allowChangingQuantity property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAllowChangingQuantity() {
        return this.allowChangingQuantity;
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
     * Gets the billingScheme property value. The billingScheme property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getBillingScheme() {
        return this.billingScheme;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(29);
        deserializerMap.put("allowChangingQuantity", (n) -> { this.setAllowChangingQuantity(n.getBooleanValue()); });
        deserializerMap.put("archivedAt", (n) -> { this.setArchivedAt(n.getStringValue()); });
        deserializerMap.put("billingScheme", (n) -> { this.setBillingScheme(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getStringValue()); });
        deserializerMap.put("hasBeenPurchased", (n) -> { this.setHasBeenPurchased(n.getBooleanValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("intervalType", (n) -> { this.setIntervalType(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("isActive", (n) -> { this.setIsActive(n.getBooleanValue()); });
        deserializerMap.put("isUnlimited", (n) -> { this.setIsUnlimited(n.getBooleanValue()); });
        deserializerMap.put("maxQuantity", (n) -> { this.setMaxQuantity(n.getIntegerValue()); });
        deserializerMap.put("meter", (n) -> { this.setMeter(n.getObjectValue(Meter::createFromDiscriminatorValue)); });
        deserializerMap.put("meterId", (n) -> { this.setMeterId(n.getStringValue()); });
        deserializerMap.put("minQuantity", (n) -> { this.setMinQuantity(n.getIntegerValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("nickname", (n) -> { this.setNickname(n.getStringValue()); });
        deserializerMap.put("organisation", (n) -> { this.setOrganisation(n.getStringValue()); });
        deserializerMap.put("planId", (n) -> { this.setPlanId(n.getStringValue()); });
        deserializerMap.put("prices", (n) -> { this.setPrices(n.getObjectValue(PricesList::createFromDiscriminatorValue)); });
        deserializerMap.put("priceType", (n) -> { this.setPriceType(n.getObjectValue(LineItemsDataPriceType::createFromDiscriminatorValue)); });
        deserializerMap.put("slug", (n) -> { this.setSlug(n.getStringValue()); });
        deserializerMap.put("stripeProductId", (n) -> { this.setStripeProductId(n.getStringValue()); });
        deserializerMap.put("tiersMode", (n) -> { this.setTiersMode(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("token", (n) -> { this.setToken(n.getObjectValue(Token::createFromDiscriminatorValue)); });
        deserializerMap.put("tokenExpiryDays", (n) -> { this.setTokenExpiryDays(n.getIntegerValue()); });
        deserializerMap.put("tokenId", (n) -> { this.setTokenId(n.getStringValue()); });
        deserializerMap.put("tokenQuantity", (n) -> { this.setTokenQuantity(n.getIntegerValue()); });
        deserializerMap.put("tokenResetBehaviour", (n) -> { this.setTokenResetBehaviour(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("unitLabel", (n) -> { this.setUnitLabel(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the hasBeenPurchased property value. Whether this line item has been purchased and has associated subscriptions/receipts.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getHasBeenPurchased() {
        return this.hasBeenPurchased;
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
     * Gets the intervalType property value. The intervalType property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getIntervalType() {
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
     * Gets the meter property value. The meter property
     * @return a {@link Meter}
     */
    @jakarta.annotation.Nullable
    public Meter getMeter() {
        return this.meter;
    }
    /**
     * Gets the meterId property value. The meterId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMeterId() {
        return this.meterId;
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
     * Gets the organisation property value. The organisation property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOrganisation() {
        return this.organisation;
    }
    /**
     * Gets the planId property value. The planId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPlanId() {
        return this.planId;
    }
    /**
     * Gets the prices property value. The prices property
     * @return a {@link PricesList}
     */
    @jakarta.annotation.Nullable
    public PricesList getPrices() {
        return this.prices;
    }
    /**
     * Gets the priceType property value. The priceType property
     * @return a {@link LineItemsDataPriceType}
     */
    @jakarta.annotation.Nullable
    public LineItemsDataPriceType getPriceType() {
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
     * Gets the stripeProductId property value. The stripeProductId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStripeProductId() {
        return this.stripeProductId;
    }
    /**
     * Gets the tiersMode property value. The tiersMode property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getTiersMode() {
        return this.tiersMode;
    }
    /**
     * Gets the token property value. The token property
     * @return a {@link Token}
     */
    @jakarta.annotation.Nullable
    public Token getToken() {
        return this.token;
    }
    /**
     * Gets the tokenExpiryDays property value. The tokenExpiryDays property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getTokenExpiryDays() {
        return this.tokenExpiryDays;
    }
    /**
     * Gets the tokenId property value. The tokenId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTokenId() {
        return this.tokenId;
    }
    /**
     * Gets the tokenQuantity property value. The tokenQuantity property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getTokenQuantity() {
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
     * Gets the unitLabel property value. The unitLabel property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUnitLabel() {
        return this.unitLabel;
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
        writer.writeBooleanValue("allowChangingQuantity", this.getAllowChangingQuantity());
        writer.writeStringValue("archivedAt", this.getArchivedAt());
        writer.writeObjectValue("billingScheme", this.getBillingScheme());
        writer.writeStringValue("createdAt", this.getCreatedAt());
        writer.writeBooleanValue("hasBeenPurchased", this.getHasBeenPurchased());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("intervalType", this.getIntervalType());
        writer.writeBooleanValue("isActive", this.getIsActive());
        writer.writeBooleanValue("isUnlimited", this.getIsUnlimited());
        writer.writeIntegerValue("maxQuantity", this.getMaxQuantity());
        writer.writeObjectValue("meter", this.getMeter());
        writer.writeStringValue("meterId", this.getMeterId());
        writer.writeIntegerValue("minQuantity", this.getMinQuantity());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("nickname", this.getNickname());
        writer.writeStringValue("organisation", this.getOrganisation());
        writer.writeStringValue("planId", this.getPlanId());
        writer.writeObjectValue("prices", this.getPrices());
        writer.writeObjectValue("priceType", this.getPriceType());
        writer.writeStringValue("slug", this.getSlug());
        writer.writeStringValue("stripeProductId", this.getStripeProductId());
        writer.writeObjectValue("tiersMode", this.getTiersMode());
        writer.writeObjectValue("token", this.getToken());
        writer.writeIntegerValue("tokenExpiryDays", this.getTokenExpiryDays());
        writer.writeStringValue("tokenId", this.getTokenId());
        writer.writeIntegerValue("tokenQuantity", this.getTokenQuantity());
        writer.writeObjectValue("tokenResetBehaviour", this.getTokenResetBehaviour());
        writer.writeStringValue("unitLabel", this.getUnitLabel());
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
     * Sets the allowChangingQuantity property value. The allowChangingQuantity property
     * @param value Value to set for the allowChangingQuantity property.
     */
    public void setAllowChangingQuantity(@jakarta.annotation.Nullable final Boolean value) {
        this.allowChangingQuantity = value;
    }
    /**
     * Sets the archivedAt property value. The archivedAt property
     * @param value Value to set for the archivedAt property.
     */
    public void setArchivedAt(@jakarta.annotation.Nullable final String value) {
        this.archivedAt = value;
    }
    /**
     * Sets the billingScheme property value. The billingScheme property
     * @param value Value to set for the billingScheme property.
     */
    public void setBillingScheme(@jakarta.annotation.Nullable final UntypedNode value) {
        this.billingScheme = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final String value) {
        this.createdAt = value;
    }
    /**
     * Sets the hasBeenPurchased property value. Whether this line item has been purchased and has associated subscriptions/receipts.
     * @param value Value to set for the hasBeenPurchased property.
     */
    public void setHasBeenPurchased(@jakarta.annotation.Nullable final Boolean value) {
        this.hasBeenPurchased = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the intervalType property value. The intervalType property
     * @param value Value to set for the intervalType property.
     */
    public void setIntervalType(@jakarta.annotation.Nullable final UntypedNode value) {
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
     * Sets the meter property value. The meter property
     * @param value Value to set for the meter property.
     */
    public void setMeter(@jakarta.annotation.Nullable final Meter value) {
        this.meter = value;
    }
    /**
     * Sets the meterId property value. The meterId property
     * @param value Value to set for the meterId property.
     */
    public void setMeterId(@jakarta.annotation.Nullable final String value) {
        this.meterId = value;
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
     * Sets the organisation property value. The organisation property
     * @param value Value to set for the organisation property.
     */
    public void setOrganisation(@jakarta.annotation.Nullable final String value) {
        this.organisation = value;
    }
    /**
     * Sets the planId property value. The planId property
     * @param value Value to set for the planId property.
     */
    public void setPlanId(@jakarta.annotation.Nullable final String value) {
        this.planId = value;
    }
    /**
     * Sets the prices property value. The prices property
     * @param value Value to set for the prices property.
     */
    public void setPrices(@jakarta.annotation.Nullable final PricesList value) {
        this.prices = value;
    }
    /**
     * Sets the priceType property value. The priceType property
     * @param value Value to set for the priceType property.
     */
    public void setPriceType(@jakarta.annotation.Nullable final LineItemsDataPriceType value) {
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
     * Sets the stripeProductId property value. The stripeProductId property
     * @param value Value to set for the stripeProductId property.
     */
    public void setStripeProductId(@jakarta.annotation.Nullable final String value) {
        this.stripeProductId = value;
    }
    /**
     * Sets the tiersMode property value. The tiersMode property
     * @param value Value to set for the tiersMode property.
     */
    public void setTiersMode(@jakarta.annotation.Nullable final UntypedNode value) {
        this.tiersMode = value;
    }
    /**
     * Sets the token property value. The token property
     * @param value Value to set for the token property.
     */
    public void setToken(@jakarta.annotation.Nullable final Token value) {
        this.token = value;
    }
    /**
     * Sets the tokenExpiryDays property value. The tokenExpiryDays property
     * @param value Value to set for the tokenExpiryDays property.
     */
    public void setTokenExpiryDays(@jakarta.annotation.Nullable final Integer value) {
        this.tokenExpiryDays = value;
    }
    /**
     * Sets the tokenId property value. The tokenId property
     * @param value Value to set for the tokenId property.
     */
    public void setTokenId(@jakarta.annotation.Nullable final String value) {
        this.tokenId = value;
    }
    /**
     * Sets the tokenQuantity property value. The tokenQuantity property
     * @param value Value to set for the tokenQuantity property.
     */
    public void setTokenQuantity(@jakarta.annotation.Nullable final Integer value) {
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
     * Sets the unitLabel property value. The unitLabel property
     * @param value Value to set for the unitLabel property.
     */
    public void setUnitLabel(@jakarta.annotation.Nullable final String value) {
        this.unitLabel = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final String value) {
        this.updatedAt = value;
    }
    /**
     * Composed type wrapper for classes {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class LineItemsDataPriceType implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link LineItemsDataPriceType}
         */
        @jakarta.annotation.Nonnull
        public static LineItemsDataPriceType createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final LineItemsDataPriceType result = new LineItemsDataPriceType();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
}
