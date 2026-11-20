package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Product settings to update.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class UpdateProductRequestSchemaSettings implements Parsable {
    /**
     * Whether to allow customers to enter promotional codes during checkout.
     */
    private Boolean allowPromoCodes;
    /**
     * Whether to enable automatic tax calculation based on customer location.
     */
    private Boolean automaticTax;
    /**
     * URL to redirect customers to if they abandon checkout.
     */
    private String cancelUrl;
    /**
     * Controls whether to prefill the customer&apos;s saved card details at checkout. One of `none`, `always`, `choice`.
     */
    private UpdateProductRequestSchemaSettingsCardPrefillPreference cardPrefillPreference;
    /**
     * Whether to collect the customer&apos;s billing address during checkout.
     */
    private Boolean collectBillingAddress;
    /**
     * Whether to collect the customer&apos;s shipping address during checkout.
     */
    private Boolean collectShippingAddress;
    /**
     * Whether customers with past due subscriptions retain their entitlements.
     */
    private Boolean pastDueEntitlements;
    /**
     * URL to redirect customers to after a successful checkout.
     */
    private String successUrl;
    /**
     * The default for whether a card is required at checkout for plans under this product. Applies only when trial days are set on the plan or in the checkout. `always` sets the card to be required, `if_required` sets the checkout to be cardless.
     */
    private UpdateProductRequestSchemaSettingsTrialCardBehaviour trialCardBehaviour;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link UpdateProductRequestSchemaSettings}
     */
    @jakarta.annotation.Nonnull
    public static UpdateProductRequestSchemaSettings createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new UpdateProductRequestSchemaSettings();
    }
    /**
     * Gets the allowPromoCodes property value. Whether to allow customers to enter promotional codes during checkout.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAllowPromoCodes() {
        return this.allowPromoCodes;
    }
    /**
     * Gets the automaticTax property value. Whether to enable automatic tax calculation based on customer location.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutomaticTax() {
        return this.automaticTax;
    }
    /**
     * Gets the cancelUrl property value. URL to redirect customers to if they abandon checkout.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCancelUrl() {
        return this.cancelUrl;
    }
    /**
     * Gets the cardPrefillPreference property value. Controls whether to prefill the customer&apos;s saved card details at checkout. One of `none`, `always`, `choice`.
     * @return a {@link UpdateProductRequestSchemaSettingsCardPrefillPreference}
     */
    @jakarta.annotation.Nullable
    public UpdateProductRequestSchemaSettingsCardPrefillPreference getCardPrefillPreference() {
        return this.cardPrefillPreference;
    }
    /**
     * Gets the collectBillingAddress property value. Whether to collect the customer&apos;s billing address during checkout.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCollectBillingAddress() {
        return this.collectBillingAddress;
    }
    /**
     * Gets the collectShippingAddress property value. Whether to collect the customer&apos;s shipping address during checkout.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCollectShippingAddress() {
        return this.collectShippingAddress;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("allowPromoCodes", (n) -> { this.setAllowPromoCodes(n.getBooleanValue()); });
        deserializerMap.put("automaticTax", (n) -> { this.setAutomaticTax(n.getBooleanValue()); });
        deserializerMap.put("cancelUrl", (n) -> { this.setCancelUrl(n.getStringValue()); });
        deserializerMap.put("cardPrefillPreference", (n) -> { this.setCardPrefillPreference(n.getEnumValue(UpdateProductRequestSchemaSettingsCardPrefillPreference::forValue)); });
        deserializerMap.put("collectBillingAddress", (n) -> { this.setCollectBillingAddress(n.getBooleanValue()); });
        deserializerMap.put("collectShippingAddress", (n) -> { this.setCollectShippingAddress(n.getBooleanValue()); });
        deserializerMap.put("pastDueEntitlements", (n) -> { this.setPastDueEntitlements(n.getBooleanValue()); });
        deserializerMap.put("successUrl", (n) -> { this.setSuccessUrl(n.getStringValue()); });
        deserializerMap.put("trialCardBehaviour", (n) -> { this.setTrialCardBehaviour(n.getEnumValue(UpdateProductRequestSchemaSettingsTrialCardBehaviour::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the pastDueEntitlements property value. Whether customers with past due subscriptions retain their entitlements.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPastDueEntitlements() {
        return this.pastDueEntitlements;
    }
    /**
     * Gets the successUrl property value. URL to redirect customers to after a successful checkout.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSuccessUrl() {
        return this.successUrl;
    }
    /**
     * Gets the trialCardBehaviour property value. The default for whether a card is required at checkout for plans under this product. Applies only when trial days are set on the plan or in the checkout. `always` sets the card to be required, `if_required` sets the checkout to be cardless.
     * @return a {@link UpdateProductRequestSchemaSettingsTrialCardBehaviour}
     */
    @jakarta.annotation.Nullable
    public UpdateProductRequestSchemaSettingsTrialCardBehaviour getTrialCardBehaviour() {
        return this.trialCardBehaviour;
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
        writer.writeBooleanValue("pastDueEntitlements", this.getPastDueEntitlements());
        writer.writeStringValue("successUrl", this.getSuccessUrl());
        writer.writeEnumValue("trialCardBehaviour", this.getTrialCardBehaviour());
    }
    /**
     * Sets the allowPromoCodes property value. Whether to allow customers to enter promotional codes during checkout.
     * @param value Value to set for the allowPromoCodes property.
     */
    public void setAllowPromoCodes(@jakarta.annotation.Nullable final Boolean value) {
        this.allowPromoCodes = value;
    }
    /**
     * Sets the automaticTax property value. Whether to enable automatic tax calculation based on customer location.
     * @param value Value to set for the automaticTax property.
     */
    public void setAutomaticTax(@jakarta.annotation.Nullable final Boolean value) {
        this.automaticTax = value;
    }
    /**
     * Sets the cancelUrl property value. URL to redirect customers to if they abandon checkout.
     * @param value Value to set for the cancelUrl property.
     */
    public void setCancelUrl(@jakarta.annotation.Nullable final String value) {
        this.cancelUrl = value;
    }
    /**
     * Sets the cardPrefillPreference property value. Controls whether to prefill the customer&apos;s saved card details at checkout. One of `none`, `always`, `choice`.
     * @param value Value to set for the cardPrefillPreference property.
     */
    public void setCardPrefillPreference(@jakarta.annotation.Nullable final UpdateProductRequestSchemaSettingsCardPrefillPreference value) {
        this.cardPrefillPreference = value;
    }
    /**
     * Sets the collectBillingAddress property value. Whether to collect the customer&apos;s billing address during checkout.
     * @param value Value to set for the collectBillingAddress property.
     */
    public void setCollectBillingAddress(@jakarta.annotation.Nullable final Boolean value) {
        this.collectBillingAddress = value;
    }
    /**
     * Sets the collectShippingAddress property value. Whether to collect the customer&apos;s shipping address during checkout.
     * @param value Value to set for the collectShippingAddress property.
     */
    public void setCollectShippingAddress(@jakarta.annotation.Nullable final Boolean value) {
        this.collectShippingAddress = value;
    }
    /**
     * Sets the pastDueEntitlements property value. Whether customers with past due subscriptions retain their entitlements.
     * @param value Value to set for the pastDueEntitlements property.
     */
    public void setPastDueEntitlements(@jakarta.annotation.Nullable final Boolean value) {
        this.pastDueEntitlements = value;
    }
    /**
     * Sets the successUrl property value. URL to redirect customers to after a successful checkout.
     * @param value Value to set for the successUrl property.
     */
    public void setSuccessUrl(@jakarta.annotation.Nullable final String value) {
        this.successUrl = value;
    }
    /**
     * Sets the trialCardBehaviour property value. The default for whether a card is required at checkout for plans under this product. Applies only when trial days are set on the plan or in the checkout. `always` sets the card to be required, `if_required` sets the checkout to be cardless.
     * @param value Value to set for the trialCardBehaviour property.
     */
    public void setTrialCardBehaviour(@jakarta.annotation.Nullable final UpdateProductRequestSchemaSettingsTrialCardBehaviour value) {
        this.trialCardBehaviour = value;
    }
}
