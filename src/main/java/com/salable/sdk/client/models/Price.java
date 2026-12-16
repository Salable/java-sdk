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
public class Price implements AdditionalDataHolder, Parsable {
    /**
     * The active property
     */
    private Boolean active;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The billing_scheme property
     */
    private String billingScheme;
    /**
     * The created property
     */
    private Integer created;
    /**
     * The currency property
     */
    private String currency;
    /**
     * The custom_unit_amount property
     */
    private UntypedNode customUnitAmount;
    /**
     * The id property
     */
    private String id;
    /**
     * The livemode property
     */
    private Boolean livemode;
    /**
     * The lookup_key property
     */
    private UntypedNode lookupKey;
    /**
     * The metadata property
     */
    private PriceMetadata metadata;
    /**
     * The nickname property
     */
    private String nickname;
    /**
     * The object property
     */
    private String objectEscaped;
    /**
     * The product property
     */
    private String product;
    /**
     * The recurring property
     */
    private Recurring recurring;
    /**
     * The tax_behavior property
     */
    private String taxBehavior;
    /**
     * The tiers_mode property
     */
    private UntypedNode tiersMode;
    /**
     * The transform_quantity property
     */
    private UntypedNode transformQuantity;
    /**
     * The type property
     */
    private String type;
    /**
     * The unit_amount property
     */
    private Integer unitAmount;
    /**
     * The unit_amount_decimal property
     */
    private String unitAmountDecimal;
    /**
     * Instantiates a new {@link Price} and sets the default values.
     */
    public Price() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link Price}
     */
    @jakarta.annotation.Nonnull
    public static Price createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new Price();
    }
    /**
     * Gets the active property value. The active property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getActive() {
        return this.active;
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
     * Gets the billing_scheme property value. The billing_scheme property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBillingScheme() {
        return this.billingScheme;
    }
    /**
     * Gets the created property value. The created property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getCreated() {
        return this.created;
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
     * Gets the custom_unit_amount property value. The custom_unit_amount property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getCustomUnitAmount() {
        return this.customUnitAmount;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(19);
        deserializerMap.put("active", (n) -> { this.setActive(n.getBooleanValue()); });
        deserializerMap.put("billing_scheme", (n) -> { this.setBillingScheme(n.getStringValue()); });
        deserializerMap.put("created", (n) -> { this.setCreated(n.getIntegerValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("custom_unit_amount", (n) -> { this.setCustomUnitAmount(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("livemode", (n) -> { this.setLivemode(n.getBooleanValue()); });
        deserializerMap.put("lookup_key", (n) -> { this.setLookupKey(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(PriceMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("nickname", (n) -> { this.setNickname(n.getStringValue()); });
        deserializerMap.put("object", (n) -> { this.setObject(n.getStringValue()); });
        deserializerMap.put("product", (n) -> { this.setProduct(n.getStringValue()); });
        deserializerMap.put("recurring", (n) -> { this.setRecurring(n.getObjectValue(Recurring::createFromDiscriminatorValue)); });
        deserializerMap.put("tax_behavior", (n) -> { this.setTaxBehavior(n.getStringValue()); });
        deserializerMap.put("tiers_mode", (n) -> { this.setTiersMode(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("transform_quantity", (n) -> { this.setTransformQuantity(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        deserializerMap.put("unit_amount", (n) -> { this.setUnitAmount(n.getIntegerValue()); });
        deserializerMap.put("unit_amount_decimal", (n) -> { this.setUnitAmountDecimal(n.getStringValue()); });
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
     * Gets the livemode property value. The livemode property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getLivemode() {
        return this.livemode;
    }
    /**
     * Gets the lookup_key property value. The lookup_key property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getLookupKey() {
        return this.lookupKey;
    }
    /**
     * Gets the metadata property value. The metadata property
     * @return a {@link PriceMetadata}
     */
    @jakarta.annotation.Nullable
    public PriceMetadata getMetadata() {
        return this.metadata;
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
     * Gets the object property value. The object property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getObject() {
        return this.objectEscaped;
    }
    /**
     * Gets the product property value. The product property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProduct() {
        return this.product;
    }
    /**
     * Gets the recurring property value. The recurring property
     * @return a {@link Recurring}
     */
    @jakarta.annotation.Nullable
    public Recurring getRecurring() {
        return this.recurring;
    }
    /**
     * Gets the tax_behavior property value. The tax_behavior property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTaxBehavior() {
        return this.taxBehavior;
    }
    /**
     * Gets the tiers_mode property value. The tiers_mode property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getTiersMode() {
        return this.tiersMode;
    }
    /**
     * Gets the transform_quantity property value. The transform_quantity property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getTransformQuantity() {
        return this.transformQuantity;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getType() {
        return this.type;
    }
    /**
     * Gets the unit_amount property value. The unit_amount property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getUnitAmount() {
        return this.unitAmount;
    }
    /**
     * Gets the unit_amount_decimal property value. The unit_amount_decimal property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUnitAmountDecimal() {
        return this.unitAmountDecimal;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("active", this.getActive());
        writer.writeStringValue("billing_scheme", this.getBillingScheme());
        writer.writeIntegerValue("created", this.getCreated());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeObjectValue("custom_unit_amount", this.getCustomUnitAmount());
        writer.writeStringValue("id", this.getId());
        writer.writeBooleanValue("livemode", this.getLivemode());
        writer.writeObjectValue("lookup_key", this.getLookupKey());
        writer.writeObjectValue("metadata", this.getMetadata());
        writer.writeStringValue("nickname", this.getNickname());
        writer.writeStringValue("object", this.getObject());
        writer.writeStringValue("product", this.getProduct());
        writer.writeObjectValue("recurring", this.getRecurring());
        writer.writeStringValue("tax_behavior", this.getTaxBehavior());
        writer.writeObjectValue("tiers_mode", this.getTiersMode());
        writer.writeObjectValue("transform_quantity", this.getTransformQuantity());
        writer.writeStringValue("type", this.getType());
        writer.writeIntegerValue("unit_amount", this.getUnitAmount());
        writer.writeStringValue("unit_amount_decimal", this.getUnitAmountDecimal());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the active property value. The active property
     * @param value Value to set for the active property.
     */
    public void setActive(@jakarta.annotation.Nullable final Boolean value) {
        this.active = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the billing_scheme property value. The billing_scheme property
     * @param value Value to set for the billing_scheme property.
     */
    public void setBillingScheme(@jakarta.annotation.Nullable final String value) {
        this.billingScheme = value;
    }
    /**
     * Sets the created property value. The created property
     * @param value Value to set for the created property.
     */
    public void setCreated(@jakarta.annotation.Nullable final Integer value) {
        this.created = value;
    }
    /**
     * Sets the currency property value. The currency property
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.currency = value;
    }
    /**
     * Sets the custom_unit_amount property value. The custom_unit_amount property
     * @param value Value to set for the custom_unit_amount property.
     */
    public void setCustomUnitAmount(@jakarta.annotation.Nullable final UntypedNode value) {
        this.customUnitAmount = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the livemode property value. The livemode property
     * @param value Value to set for the livemode property.
     */
    public void setLivemode(@jakarta.annotation.Nullable final Boolean value) {
        this.livemode = value;
    }
    /**
     * Sets the lookup_key property value. The lookup_key property
     * @param value Value to set for the lookup_key property.
     */
    public void setLookupKey(@jakarta.annotation.Nullable final UntypedNode value) {
        this.lookupKey = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final PriceMetadata value) {
        this.metadata = value;
    }
    /**
     * Sets the nickname property value. The nickname property
     * @param value Value to set for the nickname property.
     */
    public void setNickname(@jakarta.annotation.Nullable final String value) {
        this.nickname = value;
    }
    /**
     * Sets the object property value. The object property
     * @param value Value to set for the object property.
     */
    public void setObject(@jakarta.annotation.Nullable final String value) {
        this.objectEscaped = value;
    }
    /**
     * Sets the product property value. The product property
     * @param value Value to set for the product property.
     */
    public void setProduct(@jakarta.annotation.Nullable final String value) {
        this.product = value;
    }
    /**
     * Sets the recurring property value. The recurring property
     * @param value Value to set for the recurring property.
     */
    public void setRecurring(@jakarta.annotation.Nullable final Recurring value) {
        this.recurring = value;
    }
    /**
     * Sets the tax_behavior property value. The tax_behavior property
     * @param value Value to set for the tax_behavior property.
     */
    public void setTaxBehavior(@jakarta.annotation.Nullable final String value) {
        this.taxBehavior = value;
    }
    /**
     * Sets the tiers_mode property value. The tiers_mode property
     * @param value Value to set for the tiers_mode property.
     */
    public void setTiersMode(@jakarta.annotation.Nullable final UntypedNode value) {
        this.tiersMode = value;
    }
    /**
     * Sets the transform_quantity property value. The transform_quantity property
     * @param value Value to set for the transform_quantity property.
     */
    public void setTransformQuantity(@jakarta.annotation.Nullable final UntypedNode value) {
        this.transformQuantity = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
    /**
     * Sets the unit_amount property value. The unit_amount property
     * @param value Value to set for the unit_amount property.
     */
    public void setUnitAmount(@jakarta.annotation.Nullable final Integer value) {
        this.unitAmount = value;
    }
    /**
     * Sets the unit_amount_decimal property value. The unit_amount_decimal property
     * @param value Value to set for the unit_amount_decimal property.
     */
    public void setUnitAmountDecimal(@jakarta.annotation.Nullable final String value) {
        this.unitAmountDecimal = value;
    }
}
