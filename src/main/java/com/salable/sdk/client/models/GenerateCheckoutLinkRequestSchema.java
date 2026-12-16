package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class GenerateCheckoutLinkRequestSchema implements Parsable {
    /**
     * The allowPromoCodes property
     */
    private Boolean allowPromoCodes;
    /**
     * The automaticTax property
     */
    private Boolean automaticTax;
    /**
     * The cancelUrl property
     */
    private String cancelUrl;
    /**
     * The cardPrefillPreference property
     */
    private GenerateCheckoutLinkRequestSchemaCardPrefillPreference cardPrefillPreference;
    /**
     * The collectBillingAddress property
     */
    private Boolean collectBillingAddress;
    /**
     * The collectShippingAddress property
     */
    private Boolean collectShippingAddress;
    /**
     * A single Stripe coupon or promotion code to apply to the checkout session.
     */
    private java.util.List<Discounts> discounts;
    /**
     * The email property
     */
    private String email;
    /**
     * Whether a card is required at checkout. Applies only when trial days are set on a plan or in the checkout. `always` sets the card to be required, `if_required` sets the checkout to be cardless but cannot be used if any one-off line items are included on any of the plans. This is only required when the plans&apos; parent product settings have differing trial card behaviour.
     */
    private GenerateCheckoutLinkRequestSchemaPaymentMethodCollection paymentMethodCollection;
    /**
     * The successUrl property
     */
    private String successUrl;
    /**
     * The trialPeriodDays property
     */
    private Double trialPeriodDays;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link GenerateCheckoutLinkRequestSchema}
     */
    @jakarta.annotation.Nonnull
    public static GenerateCheckoutLinkRequestSchema createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new GenerateCheckoutLinkRequestSchema();
    }
    /**
     * Gets the allowPromoCodes property value. The allowPromoCodes property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAllowPromoCodes() {
        return this.allowPromoCodes;
    }
    /**
     * Gets the automaticTax property value. The automaticTax property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutomaticTax() {
        return this.automaticTax;
    }
    /**
     * Gets the cancelUrl property value. The cancelUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCancelUrl() {
        return this.cancelUrl;
    }
    /**
     * Gets the cardPrefillPreference property value. The cardPrefillPreference property
     * @return a {@link GenerateCheckoutLinkRequestSchemaCardPrefillPreference}
     */
    @jakarta.annotation.Nullable
    public GenerateCheckoutLinkRequestSchemaCardPrefillPreference getCardPrefillPreference() {
        return this.cardPrefillPreference;
    }
    /**
     * Gets the collectBillingAddress property value. The collectBillingAddress property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCollectBillingAddress() {
        return this.collectBillingAddress;
    }
    /**
     * Gets the collectShippingAddress property value. The collectShippingAddress property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCollectShippingAddress() {
        return this.collectShippingAddress;
    }
    /**
     * Gets the discounts property value. A single Stripe coupon or promotion code to apply to the checkout session.
     * @return a {@link java.util.List<Discounts>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Discounts> getDiscounts() {
        return this.discounts;
    }
    /**
     * Gets the email property value. The email property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEmail() {
        return this.email;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(11);
        deserializerMap.put("allowPromoCodes", (n) -> { this.setAllowPromoCodes(n.getBooleanValue()); });
        deserializerMap.put("automaticTax", (n) -> { this.setAutomaticTax(n.getBooleanValue()); });
        deserializerMap.put("cancelUrl", (n) -> { this.setCancelUrl(n.getStringValue()); });
        deserializerMap.put("cardPrefillPreference", (n) -> { this.setCardPrefillPreference(n.getEnumValue(GenerateCheckoutLinkRequestSchemaCardPrefillPreference::forValue)); });
        deserializerMap.put("collectBillingAddress", (n) -> { this.setCollectBillingAddress(n.getBooleanValue()); });
        deserializerMap.put("collectShippingAddress", (n) -> { this.setCollectShippingAddress(n.getBooleanValue()); });
        deserializerMap.put("discounts", (n) -> { this.setDiscounts(n.getCollectionOfObjectValues(Discounts::createFromDiscriminatorValue)); });
        deserializerMap.put("email", (n) -> { this.setEmail(n.getStringValue()); });
        deserializerMap.put("paymentMethodCollection", (n) -> { this.setPaymentMethodCollection(n.getEnumValue(GenerateCheckoutLinkRequestSchemaPaymentMethodCollection::forValue)); });
        deserializerMap.put("successUrl", (n) -> { this.setSuccessUrl(n.getStringValue()); });
        deserializerMap.put("trialPeriodDays", (n) -> { this.setTrialPeriodDays(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the paymentMethodCollection property value. Whether a card is required at checkout. Applies only when trial days are set on a plan or in the checkout. `always` sets the card to be required, `if_required` sets the checkout to be cardless but cannot be used if any one-off line items are included on any of the plans. This is only required when the plans&apos; parent product settings have differing trial card behaviour.
     * @return a {@link GenerateCheckoutLinkRequestSchemaPaymentMethodCollection}
     */
    @jakarta.annotation.Nullable
    public GenerateCheckoutLinkRequestSchemaPaymentMethodCollection getPaymentMethodCollection() {
        return this.paymentMethodCollection;
    }
    /**
     * Gets the successUrl property value. The successUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSuccessUrl() {
        return this.successUrl;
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
        writer.writeBooleanValue("allowPromoCodes", this.getAllowPromoCodes());
        writer.writeBooleanValue("automaticTax", this.getAutomaticTax());
        writer.writeStringValue("cancelUrl", this.getCancelUrl());
        writer.writeEnumValue("cardPrefillPreference", this.getCardPrefillPreference());
        writer.writeBooleanValue("collectBillingAddress", this.getCollectBillingAddress());
        writer.writeBooleanValue("collectShippingAddress", this.getCollectShippingAddress());
        writer.writeCollectionOfObjectValues("discounts", this.getDiscounts());
        writer.writeStringValue("email", this.getEmail());
        writer.writeEnumValue("paymentMethodCollection", this.getPaymentMethodCollection());
        writer.writeStringValue("successUrl", this.getSuccessUrl());
        writer.writeDoubleValue("trialPeriodDays", this.getTrialPeriodDays());
    }
    /**
     * Sets the allowPromoCodes property value. The allowPromoCodes property
     * @param value Value to set for the allowPromoCodes property.
     */
    public void setAllowPromoCodes(@jakarta.annotation.Nullable final Boolean value) {
        this.allowPromoCodes = value;
    }
    /**
     * Sets the automaticTax property value. The automaticTax property
     * @param value Value to set for the automaticTax property.
     */
    public void setAutomaticTax(@jakarta.annotation.Nullable final Boolean value) {
        this.automaticTax = value;
    }
    /**
     * Sets the cancelUrl property value. The cancelUrl property
     * @param value Value to set for the cancelUrl property.
     */
    public void setCancelUrl(@jakarta.annotation.Nullable final String value) {
        this.cancelUrl = value;
    }
    /**
     * Sets the cardPrefillPreference property value. The cardPrefillPreference property
     * @param value Value to set for the cardPrefillPreference property.
     */
    public void setCardPrefillPreference(@jakarta.annotation.Nullable final GenerateCheckoutLinkRequestSchemaCardPrefillPreference value) {
        this.cardPrefillPreference = value;
    }
    /**
     * Sets the collectBillingAddress property value. The collectBillingAddress property
     * @param value Value to set for the collectBillingAddress property.
     */
    public void setCollectBillingAddress(@jakarta.annotation.Nullable final Boolean value) {
        this.collectBillingAddress = value;
    }
    /**
     * Sets the collectShippingAddress property value. The collectShippingAddress property
     * @param value Value to set for the collectShippingAddress property.
     */
    public void setCollectShippingAddress(@jakarta.annotation.Nullable final Boolean value) {
        this.collectShippingAddress = value;
    }
    /**
     * Sets the discounts property value. A single Stripe coupon or promotion code to apply to the checkout session.
     * @param value Value to set for the discounts property.
     */
    public void setDiscounts(@jakarta.annotation.Nullable final java.util.List<Discounts> value) {
        this.discounts = value;
    }
    /**
     * Sets the email property value. The email property
     * @param value Value to set for the email property.
     */
    public void setEmail(@jakarta.annotation.Nullable final String value) {
        this.email = value;
    }
    /**
     * Sets the paymentMethodCollection property value. Whether a card is required at checkout. Applies only when trial days are set on a plan or in the checkout. `always` sets the card to be required, `if_required` sets the checkout to be cardless but cannot be used if any one-off line items are included on any of the plans. This is only required when the plans&apos; parent product settings have differing trial card behaviour.
     * @param value Value to set for the paymentMethodCollection property.
     */
    public void setPaymentMethodCollection(@jakarta.annotation.Nullable final GenerateCheckoutLinkRequestSchemaPaymentMethodCollection value) {
        this.paymentMethodCollection = value;
    }
    /**
     * Sets the successUrl property value. The successUrl property
     * @param value Value to set for the successUrl property.
     */
    public void setSuccessUrl(@jakarta.annotation.Nullable final String value) {
        this.successUrl = value;
    }
    /**
     * Sets the trialPeriodDays property value. The trialPeriodDays property
     * @param value Value to set for the trialPeriodDays property.
     */
    public void setTrialPeriodDays(@jakarta.annotation.Nullable final Double value) {
        this.trialPeriodDays = value;
    }
}
