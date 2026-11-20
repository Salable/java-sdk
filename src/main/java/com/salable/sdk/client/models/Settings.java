package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class Settings implements Parsable {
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
    private UntypedNode cardPrefillPreference;
    /**
     * The collectBillingAddress property
     */
    private Boolean collectBillingAddress;
    /**
     * The collectShippingAddress property
     */
    private Boolean collectShippingAddress;
    /**
     * The createdAt property
     */
    private String createdAt;
    /**
     * The id property
     */
    private String id;
    /**
     * The organisation property
     */
    private String organisation;
    /**
     * The pastDueEntitlements property
     */
    private Boolean pastDueEntitlements;
    /**
     * The productId property
     */
    private String productId;
    /**
     * The successUrl property
     */
    private String successUrl;
    /**
     * The trialCardBehaviour property
     */
    private SettingsTrialCardBehaviour trialCardBehaviour;
    /**
     * The updatedAt property
     */
    private String updatedAt;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link Settings}
     */
    @jakarta.annotation.Nonnull
    public static Settings createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new Settings();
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
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getCardPrefillPreference() {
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(14);
        deserializerMap.put("allowPromoCodes", (n) -> { this.setAllowPromoCodes(n.getBooleanValue()); });
        deserializerMap.put("automaticTax", (n) -> { this.setAutomaticTax(n.getBooleanValue()); });
        deserializerMap.put("cancelUrl", (n) -> { this.setCancelUrl(n.getStringValue()); });
        deserializerMap.put("cardPrefillPreference", (n) -> { this.setCardPrefillPreference(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("collectBillingAddress", (n) -> { this.setCollectBillingAddress(n.getBooleanValue()); });
        deserializerMap.put("collectShippingAddress", (n) -> { this.setCollectShippingAddress(n.getBooleanValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("organisation", (n) -> { this.setOrganisation(n.getStringValue()); });
        deserializerMap.put("pastDueEntitlements", (n) -> { this.setPastDueEntitlements(n.getBooleanValue()); });
        deserializerMap.put("productId", (n) -> { this.setProductId(n.getStringValue()); });
        deserializerMap.put("successUrl", (n) -> { this.setSuccessUrl(n.getStringValue()); });
        deserializerMap.put("trialCardBehaviour", (n) -> { this.setTrialCardBehaviour(n.getObjectValue(SettingsTrialCardBehaviour::createFromDiscriminatorValue)); });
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
     * Gets the organisation property value. The organisation property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOrganisation() {
        return this.organisation;
    }
    /**
     * Gets the pastDueEntitlements property value. The pastDueEntitlements property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPastDueEntitlements() {
        return this.pastDueEntitlements;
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
     * Gets the successUrl property value. The successUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSuccessUrl() {
        return this.successUrl;
    }
    /**
     * Gets the trialCardBehaviour property value. The trialCardBehaviour property
     * @return a {@link SettingsTrialCardBehaviour}
     */
    @jakarta.annotation.Nullable
    public SettingsTrialCardBehaviour getTrialCardBehaviour() {
        return this.trialCardBehaviour;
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
        writer.writeBooleanValue("allowPromoCodes", this.getAllowPromoCodes());
        writer.writeBooleanValue("automaticTax", this.getAutomaticTax());
        writer.writeStringValue("cancelUrl", this.getCancelUrl());
        writer.writeObjectValue("cardPrefillPreference", this.getCardPrefillPreference());
        writer.writeBooleanValue("collectBillingAddress", this.getCollectBillingAddress());
        writer.writeBooleanValue("collectShippingAddress", this.getCollectShippingAddress());
        writer.writeStringValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("organisation", this.getOrganisation());
        writer.writeBooleanValue("pastDueEntitlements", this.getPastDueEntitlements());
        writer.writeStringValue("productId", this.getProductId());
        writer.writeStringValue("successUrl", this.getSuccessUrl());
        writer.writeObjectValue("trialCardBehaviour", this.getTrialCardBehaviour());
        writer.writeStringValue("updatedAt", this.getUpdatedAt());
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
    public void setCardPrefillPreference(@jakarta.annotation.Nullable final UntypedNode value) {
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
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final String value) {
        this.createdAt = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the organisation property value. The organisation property
     * @param value Value to set for the organisation property.
     */
    public void setOrganisation(@jakarta.annotation.Nullable final String value) {
        this.organisation = value;
    }
    /**
     * Sets the pastDueEntitlements property value. The pastDueEntitlements property
     * @param value Value to set for the pastDueEntitlements property.
     */
    public void setPastDueEntitlements(@jakarta.annotation.Nullable final Boolean value) {
        this.pastDueEntitlements = value;
    }
    /**
     * Sets the productId property value. The productId property
     * @param value Value to set for the productId property.
     */
    public void setProductId(@jakarta.annotation.Nullable final String value) {
        this.productId = value;
    }
    /**
     * Sets the successUrl property value. The successUrl property
     * @param value Value to set for the successUrl property.
     */
    public void setSuccessUrl(@jakarta.annotation.Nullable final String value) {
        this.successUrl = value;
    }
    /**
     * Sets the trialCardBehaviour property value. The trialCardBehaviour property
     * @param value Value to set for the trialCardBehaviour property.
     */
    public void setTrialCardBehaviour(@jakarta.annotation.Nullable final SettingsTrialCardBehaviour value) {
        this.trialCardBehaviour = value;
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
    public static class SettingsTrialCardBehaviour implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link SettingsTrialCardBehaviour}
         */
        @jakarta.annotation.Nonnull
        public static SettingsTrialCardBehaviour createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final SettingsTrialCardBehaviour result = new SettingsTrialCardBehaviour();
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
