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
public class LinesData implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amount property
     */
    private Integer amount;
    /**
     * The amount_excluding_tax property
     */
    private Integer amountExcludingTax;
    /**
     * The currency property
     */
    private String currency;
    /**
     * The description property
     */
    private String description;
    /**
     * The discountable property
     */
    private Boolean discountable;
    /**
     * The discount_amounts property
     */
    private UntypedNode discountAmounts;
    /**
     * The discounts property
     */
    private UntypedNode discounts;
    /**
     * The id property
     */
    private String id;
    /**
     * The invoice property
     */
    private String invoice;
    /**
     * The invoice_item property
     */
    private String invoiceItem;
    /**
     * The livemode property
     */
    private Boolean livemode;
    /**
     * The metadata property
     */
    private Metadata metadata;
    /**
     * The object property
     */
    private String objectEscaped;
    /**
     * The parent property
     */
    private Parent parent;
    /**
     * The period property
     */
    private Period period;
    /**
     * The plan property
     */
    private LinesDataPlan plan;
    /**
     * The pretax_credit_amounts property
     */
    private UntypedNode pretaxCreditAmounts;
    /**
     * The price property
     */
    private Price price;
    /**
     * The pricing property
     */
    private Pricing pricing;
    /**
     * The proration property
     */
    private Boolean proration;
    /**
     * The proration_details property
     */
    private DataProrationDetails prorationDetails;
    /**
     * The quantity property
     */
    private Integer quantity;
    /**
     * The subscription property
     */
    private String subscription;
    /**
     * The subscription_item property
     */
    private String subscriptionItem;
    /**
     * The tax_amounts property
     */
    private UntypedNode taxAmounts;
    /**
     * The taxes property
     */
    private UntypedNode taxes;
    /**
     * The tax_rates property
     */
    private UntypedNode taxRates;
    /**
     * The type property
     */
    private String type;
    /**
     * The unit_amount_excluding_tax property
     */
    private String unitAmountExcludingTax;
    /**
     * Instantiates a new {@link LinesData} and sets the default values.
     */
    public LinesData() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link LinesData}
     */
    @jakarta.annotation.Nonnull
    public static LinesData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new LinesData();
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
     * Gets the amount property value. The amount property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getAmount() {
        return this.amount;
    }
    /**
     * Gets the amount_excluding_tax property value. The amount_excluding_tax property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getAmountExcludingTax() {
        return this.amountExcludingTax;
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
     * Gets the description property value. The description property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * Gets the discountable property value. The discountable property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getDiscountable() {
        return this.discountable;
    }
    /**
     * Gets the discount_amounts property value. The discount_amounts property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getDiscountAmounts() {
        return this.discountAmounts;
    }
    /**
     * Gets the discounts property value. The discounts property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getDiscounts() {
        return this.discounts;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(29);
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getIntegerValue()); });
        deserializerMap.put("amount_excluding_tax", (n) -> { this.setAmountExcludingTax(n.getIntegerValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("discountable", (n) -> { this.setDiscountable(n.getBooleanValue()); });
        deserializerMap.put("discount_amounts", (n) -> { this.setDiscountAmounts(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("discounts", (n) -> { this.setDiscounts(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("invoice", (n) -> { this.setInvoice(n.getStringValue()); });
        deserializerMap.put("invoice_item", (n) -> { this.setInvoiceItem(n.getStringValue()); });
        deserializerMap.put("livemode", (n) -> { this.setLivemode(n.getBooleanValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(Metadata::createFromDiscriminatorValue)); });
        deserializerMap.put("object", (n) -> { this.setObject(n.getStringValue()); });
        deserializerMap.put("parent", (n) -> { this.setParent(n.getObjectValue(Parent::createFromDiscriminatorValue)); });
        deserializerMap.put("period", (n) -> { this.setPeriod(n.getObjectValue(Period::createFromDiscriminatorValue)); });
        deserializerMap.put("plan", (n) -> { this.setPlan(n.getObjectValue(LinesDataPlan::createFromDiscriminatorValue)); });
        deserializerMap.put("pretax_credit_amounts", (n) -> { this.setPretaxCreditAmounts(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("price", (n) -> { this.setPrice(n.getObjectValue(Price::createFromDiscriminatorValue)); });
        deserializerMap.put("pricing", (n) -> { this.setPricing(n.getObjectValue(Pricing::createFromDiscriminatorValue)); });
        deserializerMap.put("proration", (n) -> { this.setProration(n.getBooleanValue()); });
        deserializerMap.put("proration_details", (n) -> { this.setProrationDetails(n.getObjectValue(DataProrationDetails::createFromDiscriminatorValue)); });
        deserializerMap.put("quantity", (n) -> { this.setQuantity(n.getIntegerValue()); });
        deserializerMap.put("subscription", (n) -> { this.setSubscription(n.getStringValue()); });
        deserializerMap.put("subscription_item", (n) -> { this.setSubscriptionItem(n.getStringValue()); });
        deserializerMap.put("tax_amounts", (n) -> { this.setTaxAmounts(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("taxes", (n) -> { this.setTaxes(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("tax_rates", (n) -> { this.setTaxRates(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        deserializerMap.put("unit_amount_excluding_tax", (n) -> { this.setUnitAmountExcludingTax(n.getStringValue()); });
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
     * Gets the invoice property value. The invoice property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInvoice() {
        return this.invoice;
    }
    /**
     * Gets the invoice_item property value. The invoice_item property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInvoiceItem() {
        return this.invoiceItem;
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
     * Gets the metadata property value. The metadata property
     * @return a {@link Metadata}
     */
    @jakarta.annotation.Nullable
    public Metadata getMetadata() {
        return this.metadata;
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
     * Gets the parent property value. The parent property
     * @return a {@link Parent}
     */
    @jakarta.annotation.Nullable
    public Parent getParent() {
        return this.parent;
    }
    /**
     * Gets the period property value. The period property
     * @return a {@link Period}
     */
    @jakarta.annotation.Nullable
    public Period getPeriod() {
        return this.period;
    }
    /**
     * Gets the plan property value. The plan property
     * @return a {@link LinesDataPlan}
     */
    @jakarta.annotation.Nullable
    public LinesDataPlan getPlan() {
        return this.plan;
    }
    /**
     * Gets the pretax_credit_amounts property value. The pretax_credit_amounts property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getPretaxCreditAmounts() {
        return this.pretaxCreditAmounts;
    }
    /**
     * Gets the price property value. The price property
     * @return a {@link Price}
     */
    @jakarta.annotation.Nullable
    public Price getPrice() {
        return this.price;
    }
    /**
     * Gets the pricing property value. The pricing property
     * @return a {@link Pricing}
     */
    @jakarta.annotation.Nullable
    public Pricing getPricing() {
        return this.pricing;
    }
    /**
     * Gets the proration property value. The proration property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getProration() {
        return this.proration;
    }
    /**
     * Gets the proration_details property value. The proration_details property
     * @return a {@link DataProrationDetails}
     */
    @jakarta.annotation.Nullable
    public DataProrationDetails getProrationDetails() {
        return this.prorationDetails;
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
     * Gets the subscription property value. The subscription property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSubscription() {
        return this.subscription;
    }
    /**
     * Gets the subscription_item property value. The subscription_item property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSubscriptionItem() {
        return this.subscriptionItem;
    }
    /**
     * Gets the tax_amounts property value. The tax_amounts property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getTaxAmounts() {
        return this.taxAmounts;
    }
    /**
     * Gets the taxes property value. The taxes property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getTaxes() {
        return this.taxes;
    }
    /**
     * Gets the tax_rates property value. The tax_rates property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getTaxRates() {
        return this.taxRates;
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
     * Gets the unit_amount_excluding_tax property value. The unit_amount_excluding_tax property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUnitAmountExcludingTax() {
        return this.unitAmountExcludingTax;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("amount", this.getAmount());
        writer.writeIntegerValue("amount_excluding_tax", this.getAmountExcludingTax());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeStringValue("description", this.getDescription());
        writer.writeBooleanValue("discountable", this.getDiscountable());
        writer.writeObjectValue("discount_amounts", this.getDiscountAmounts());
        writer.writeObjectValue("discounts", this.getDiscounts());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("invoice", this.getInvoice());
        writer.writeStringValue("invoice_item", this.getInvoiceItem());
        writer.writeBooleanValue("livemode", this.getLivemode());
        writer.writeObjectValue("metadata", this.getMetadata());
        writer.writeStringValue("object", this.getObject());
        writer.writeObjectValue("parent", this.getParent());
        writer.writeObjectValue("period", this.getPeriod());
        writer.writeObjectValue("plan", this.getPlan());
        writer.writeObjectValue("pretax_credit_amounts", this.getPretaxCreditAmounts());
        writer.writeObjectValue("price", this.getPrice());
        writer.writeObjectValue("pricing", this.getPricing());
        writer.writeBooleanValue("proration", this.getProration());
        writer.writeObjectValue("proration_details", this.getProrationDetails());
        writer.writeIntegerValue("quantity", this.getQuantity());
        writer.writeStringValue("subscription", this.getSubscription());
        writer.writeStringValue("subscription_item", this.getSubscriptionItem());
        writer.writeObjectValue("tax_amounts", this.getTaxAmounts());
        writer.writeObjectValue("taxes", this.getTaxes());
        writer.writeObjectValue("tax_rates", this.getTaxRates());
        writer.writeStringValue("type", this.getType());
        writer.writeStringValue("unit_amount_excluding_tax", this.getUnitAmountExcludingTax());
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
     * Sets the amount property value. The amount property
     * @param value Value to set for the amount property.
     */
    public void setAmount(@jakarta.annotation.Nullable final Integer value) {
        this.amount = value;
    }
    /**
     * Sets the amount_excluding_tax property value. The amount_excluding_tax property
     * @param value Value to set for the amount_excluding_tax property.
     */
    public void setAmountExcludingTax(@jakarta.annotation.Nullable final Integer value) {
        this.amountExcludingTax = value;
    }
    /**
     * Sets the currency property value. The currency property
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.currency = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the discountable property value. The discountable property
     * @param value Value to set for the discountable property.
     */
    public void setDiscountable(@jakarta.annotation.Nullable final Boolean value) {
        this.discountable = value;
    }
    /**
     * Sets the discount_amounts property value. The discount_amounts property
     * @param value Value to set for the discount_amounts property.
     */
    public void setDiscountAmounts(@jakarta.annotation.Nullable final UntypedNode value) {
        this.discountAmounts = value;
    }
    /**
     * Sets the discounts property value. The discounts property
     * @param value Value to set for the discounts property.
     */
    public void setDiscounts(@jakarta.annotation.Nullable final UntypedNode value) {
        this.discounts = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the invoice property value. The invoice property
     * @param value Value to set for the invoice property.
     */
    public void setInvoice(@jakarta.annotation.Nullable final String value) {
        this.invoice = value;
    }
    /**
     * Sets the invoice_item property value. The invoice_item property
     * @param value Value to set for the invoice_item property.
     */
    public void setInvoiceItem(@jakarta.annotation.Nullable final String value) {
        this.invoiceItem = value;
    }
    /**
     * Sets the livemode property value. The livemode property
     * @param value Value to set for the livemode property.
     */
    public void setLivemode(@jakarta.annotation.Nullable final Boolean value) {
        this.livemode = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final Metadata value) {
        this.metadata = value;
    }
    /**
     * Sets the object property value. The object property
     * @param value Value to set for the object property.
     */
    public void setObject(@jakarta.annotation.Nullable final String value) {
        this.objectEscaped = value;
    }
    /**
     * Sets the parent property value. The parent property
     * @param value Value to set for the parent property.
     */
    public void setParent(@jakarta.annotation.Nullable final Parent value) {
        this.parent = value;
    }
    /**
     * Sets the period property value. The period property
     * @param value Value to set for the period property.
     */
    public void setPeriod(@jakarta.annotation.Nullable final Period value) {
        this.period = value;
    }
    /**
     * Sets the plan property value. The plan property
     * @param value Value to set for the plan property.
     */
    public void setPlan(@jakarta.annotation.Nullable final LinesDataPlan value) {
        this.plan = value;
    }
    /**
     * Sets the pretax_credit_amounts property value. The pretax_credit_amounts property
     * @param value Value to set for the pretax_credit_amounts property.
     */
    public void setPretaxCreditAmounts(@jakarta.annotation.Nullable final UntypedNode value) {
        this.pretaxCreditAmounts = value;
    }
    /**
     * Sets the price property value. The price property
     * @param value Value to set for the price property.
     */
    public void setPrice(@jakarta.annotation.Nullable final Price value) {
        this.price = value;
    }
    /**
     * Sets the pricing property value. The pricing property
     * @param value Value to set for the pricing property.
     */
    public void setPricing(@jakarta.annotation.Nullable final Pricing value) {
        this.pricing = value;
    }
    /**
     * Sets the proration property value. The proration property
     * @param value Value to set for the proration property.
     */
    public void setProration(@jakarta.annotation.Nullable final Boolean value) {
        this.proration = value;
    }
    /**
     * Sets the proration_details property value. The proration_details property
     * @param value Value to set for the proration_details property.
     */
    public void setProrationDetails(@jakarta.annotation.Nullable final DataProrationDetails value) {
        this.prorationDetails = value;
    }
    /**
     * Sets the quantity property value. The quantity property
     * @param value Value to set for the quantity property.
     */
    public void setQuantity(@jakarta.annotation.Nullable final Integer value) {
        this.quantity = value;
    }
    /**
     * Sets the subscription property value. The subscription property
     * @param value Value to set for the subscription property.
     */
    public void setSubscription(@jakarta.annotation.Nullable final String value) {
        this.subscription = value;
    }
    /**
     * Sets the subscription_item property value. The subscription_item property
     * @param value Value to set for the subscription_item property.
     */
    public void setSubscriptionItem(@jakarta.annotation.Nullable final String value) {
        this.subscriptionItem = value;
    }
    /**
     * Sets the tax_amounts property value. The tax_amounts property
     * @param value Value to set for the tax_amounts property.
     */
    public void setTaxAmounts(@jakarta.annotation.Nullable final UntypedNode value) {
        this.taxAmounts = value;
    }
    /**
     * Sets the taxes property value. The taxes property
     * @param value Value to set for the taxes property.
     */
    public void setTaxes(@jakarta.annotation.Nullable final UntypedNode value) {
        this.taxes = value;
    }
    /**
     * Sets the tax_rates property value. The tax_rates property
     * @param value Value to set for the tax_rates property.
     */
    public void setTaxRates(@jakarta.annotation.Nullable final UntypedNode value) {
        this.taxRates = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
    /**
     * Sets the unit_amount_excluding_tax property value. The unit_amount_excluding_tax property
     * @param value Value to set for the unit_amount_excluding_tax property.
     */
    public void setUnitAmountExcludingTax(@jakarta.annotation.Nullable final String value) {
        this.unitAmountExcludingTax = value;
    }
}
