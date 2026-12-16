package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class Post implements Parsable {
    /**
     * Whether to allow customers to enter promotional codes during checkout. Defaults to product setting if not specified.
     */
    private Boolean allowPromoCodes;
    /**
     * Whether to enable automatic tax calculation based on customer location. Defaults to product setting if not specified.
     */
    private Boolean automaticTax;
    /**
     * The URL to redirect the customer to if they cancel the checkout. If not provided, falls back to the product default setting, then the Salable-hosted cancel page.
     */
    private String cancelUrl;
    /**
     * Controls how saved payment methods are handled. Options: &quot;always&quot; (always save), &quot;choice&quot; (customer chooses), &quot;none&quot; (never save). Defaults to product setting if not specified.
     */
    private PostCardPrefillPreference cardPrefillPreference;
    /**
     * Whether to collect the customer billing address during checkout. Defaults to product setting if not specified.
     */
    private Boolean collectBillingAddress;
    /**
     * Whether to collect the customer shipping address during checkout. Defaults to product setting if not specified.
     */
    private Boolean collectShippingAddress;
    /**
     * The case-insensitive three-letter ISO 4217 currency code (e.g., USD, GBP, EUR). Input is normalized to canonical uppercase. If not provided the checkout will use geolocation. For geolocation to work all line item prices on the plan must have the same default currency.
     */
    private PostCurrency currency;
    /**
     * A single Stripe coupon or promotion code to apply to the checkout session.
     */
    private java.util.List<PostDiscounts> discounts;
    /**
     * The email address of the customer. If the owner already exists in the system and does not have a Stripe email it will be used to either create or update the Stripe customer record.
     */
    private String email;
    /**
     * The unique identifier for the grantee who will receive access. Can be an individual grantee ID or a group ID (starting with grp_). If not provided, a new group will be created for the owner.
     */
    private String grantee;
    /**
     * The billing interval for recurring charges (e.g., month, year). Required for subscription mode. Set to null for one-time payments.
     */
    private PostInterval interval;
    /**
     * The number of intervals between billings. For example, intervalCount of 3 with interval of month represents billing every 3 months.
     */
    private Double intervalCount;
    /**
     * Optionally set config for each line item by using the line item slug as the key in the object.
     */
    private ApiCheckoutPostMetadata metadata;
    /**
     * The unique identifier for the owner who will purchase the subscription
     */
    private String owner;
    /**
     * Whether a card is required at checkout. Applies only when trial days are set on the plan or in the checkout. `always` sets the card to be required, `if_required` sets the checkout to be cardless but cannot be used if any one-off line items are included on the plan. Defaults to the plan&apos;s product settings trial card behaviour.
     */
    private PostPaymentMethodCollection paymentMethodCollection;
    /**
     * The unique identifier of the plan to checkout
     */
    private String planId;
    /**
     * The URL to redirect the customer to after successful payment. If not provided, falls back to the product default setting, then the Salable-hosted success page.
     */
    private String successUrl;
    /**
     * The number of days for the trial period on subscription. If not provided, falls back to the plan default trial period.
     */
    private Double trialPeriodDays;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link Post}
     */
    @jakarta.annotation.Nonnull
    public static Post createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new Post();
    }
    /**
     * Gets the allowPromoCodes property value. Whether to allow customers to enter promotional codes during checkout. Defaults to product setting if not specified.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAllowPromoCodes() {
        return this.allowPromoCodes;
    }
    /**
     * Gets the automaticTax property value. Whether to enable automatic tax calculation based on customer location. Defaults to product setting if not specified.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutomaticTax() {
        return this.automaticTax;
    }
    /**
     * Gets the cancelUrl property value. The URL to redirect the customer to if they cancel the checkout. If not provided, falls back to the product default setting, then the Salable-hosted cancel page.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCancelUrl() {
        return this.cancelUrl;
    }
    /**
     * Gets the cardPrefillPreference property value. Controls how saved payment methods are handled. Options: &quot;always&quot; (always save), &quot;choice&quot; (customer chooses), &quot;none&quot; (never save). Defaults to product setting if not specified.
     * @return a {@link PostCardPrefillPreference}
     */
    @jakarta.annotation.Nullable
    public PostCardPrefillPreference getCardPrefillPreference() {
        return this.cardPrefillPreference;
    }
    /**
     * Gets the collectBillingAddress property value. Whether to collect the customer billing address during checkout. Defaults to product setting if not specified.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCollectBillingAddress() {
        return this.collectBillingAddress;
    }
    /**
     * Gets the collectShippingAddress property value. Whether to collect the customer shipping address during checkout. Defaults to product setting if not specified.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCollectShippingAddress() {
        return this.collectShippingAddress;
    }
    /**
     * Gets the currency property value. The case-insensitive three-letter ISO 4217 currency code (e.g., USD, GBP, EUR). Input is normalized to canonical uppercase. If not provided the checkout will use geolocation. For geolocation to work all line item prices on the plan must have the same default currency.
     * @return a {@link PostCurrency}
     */
    @jakarta.annotation.Nullable
    public PostCurrency getCurrency() {
        return this.currency;
    }
    /**
     * Gets the discounts property value. A single Stripe coupon or promotion code to apply to the checkout session.
     * @return a {@link java.util.List<PostDiscounts>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PostDiscounts> getDiscounts() {
        return this.discounts;
    }
    /**
     * Gets the email property value. The email address of the customer. If the owner already exists in the system and does not have a Stripe email it will be used to either create or update the Stripe customer record.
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(18);
        deserializerMap.put("allowPromoCodes", (n) -> { this.setAllowPromoCodes(n.getBooleanValue()); });
        deserializerMap.put("automaticTax", (n) -> { this.setAutomaticTax(n.getBooleanValue()); });
        deserializerMap.put("cancelUrl", (n) -> { this.setCancelUrl(n.getStringValue()); });
        deserializerMap.put("cardPrefillPreference", (n) -> { this.setCardPrefillPreference(n.getEnumValue(PostCardPrefillPreference::forValue)); });
        deserializerMap.put("collectBillingAddress", (n) -> { this.setCollectBillingAddress(n.getBooleanValue()); });
        deserializerMap.put("collectShippingAddress", (n) -> { this.setCollectShippingAddress(n.getBooleanValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getEnumValue(PostCurrency::forValue)); });
        deserializerMap.put("discounts", (n) -> { this.setDiscounts(n.getCollectionOfObjectValues(PostDiscounts::createFromDiscriminatorValue)); });
        deserializerMap.put("email", (n) -> { this.setEmail(n.getStringValue()); });
        deserializerMap.put("grantee", (n) -> { this.setGrantee(n.getStringValue()); });
        deserializerMap.put("interval", (n) -> { this.setInterval(n.getObjectValue(PostInterval::createFromDiscriminatorValue)); });
        deserializerMap.put("intervalCount", (n) -> { this.setIntervalCount(n.getDoubleValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(ApiCheckoutPostMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("owner", (n) -> { this.setOwner(n.getStringValue()); });
        deserializerMap.put("paymentMethodCollection", (n) -> { this.setPaymentMethodCollection(n.getEnumValue(PostPaymentMethodCollection::forValue)); });
        deserializerMap.put("planId", (n) -> { this.setPlanId(n.getStringValue()); });
        deserializerMap.put("successUrl", (n) -> { this.setSuccessUrl(n.getStringValue()); });
        deserializerMap.put("trialPeriodDays", (n) -> { this.setTrialPeriodDays(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the grantee property value. The unique identifier for the grantee who will receive access. Can be an individual grantee ID or a group ID (starting with grp_). If not provided, a new group will be created for the owner.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getGrantee() {
        return this.grantee;
    }
    /**
     * Gets the interval property value. The billing interval for recurring charges (e.g., month, year). Required for subscription mode. Set to null for one-time payments.
     * @return a {@link PostInterval}
     */
    @jakarta.annotation.Nullable
    public PostInterval getInterval() {
        return this.interval;
    }
    /**
     * Gets the intervalCount property value. The number of intervals between billings. For example, intervalCount of 3 with interval of month represents billing every 3 months.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getIntervalCount() {
        return this.intervalCount;
    }
    /**
     * Gets the metadata property value. Optionally set config for each line item by using the line item slug as the key in the object.
     * @return a {@link ApiCheckoutPostMetadata}
     */
    @jakarta.annotation.Nullable
    public ApiCheckoutPostMetadata getMetadata() {
        return this.metadata;
    }
    /**
     * Gets the owner property value. The unique identifier for the owner who will purchase the subscription
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOwner() {
        return this.owner;
    }
    /**
     * Gets the paymentMethodCollection property value. Whether a card is required at checkout. Applies only when trial days are set on the plan or in the checkout. `always` sets the card to be required, `if_required` sets the checkout to be cardless but cannot be used if any one-off line items are included on the plan. Defaults to the plan&apos;s product settings trial card behaviour.
     * @return a {@link PostPaymentMethodCollection}
     */
    @jakarta.annotation.Nullable
    public PostPaymentMethodCollection getPaymentMethodCollection() {
        return this.paymentMethodCollection;
    }
    /**
     * Gets the planId property value. The unique identifier of the plan to checkout
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPlanId() {
        return this.planId;
    }
    /**
     * Gets the successUrl property value. The URL to redirect the customer to after successful payment. If not provided, falls back to the product default setting, then the Salable-hosted success page.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSuccessUrl() {
        return this.successUrl;
    }
    /**
     * Gets the trialPeriodDays property value. The number of days for the trial period on subscription. If not provided, falls back to the plan default trial period.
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
        writer.writeEnumValue("currency", this.getCurrency());
        writer.writeCollectionOfObjectValues("discounts", this.getDiscounts());
        writer.writeStringValue("email", this.getEmail());
        writer.writeStringValue("grantee", this.getGrantee());
        writer.writeObjectValue("interval", this.getInterval());
        writer.writeDoubleValue("intervalCount", this.getIntervalCount());
        writer.writeObjectValue("metadata", this.getMetadata());
        writer.writeStringValue("owner", this.getOwner());
        writer.writeEnumValue("paymentMethodCollection", this.getPaymentMethodCollection());
        writer.writeStringValue("planId", this.getPlanId());
        writer.writeStringValue("successUrl", this.getSuccessUrl());
        writer.writeDoubleValue("trialPeriodDays", this.getTrialPeriodDays());
    }
    /**
     * Sets the allowPromoCodes property value. Whether to allow customers to enter promotional codes during checkout. Defaults to product setting if not specified.
     * @param value Value to set for the allowPromoCodes property.
     */
    public void setAllowPromoCodes(@jakarta.annotation.Nullable final Boolean value) {
        this.allowPromoCodes = value;
    }
    /**
     * Sets the automaticTax property value. Whether to enable automatic tax calculation based on customer location. Defaults to product setting if not specified.
     * @param value Value to set for the automaticTax property.
     */
    public void setAutomaticTax(@jakarta.annotation.Nullable final Boolean value) {
        this.automaticTax = value;
    }
    /**
     * Sets the cancelUrl property value. The URL to redirect the customer to if they cancel the checkout. If not provided, falls back to the product default setting, then the Salable-hosted cancel page.
     * @param value Value to set for the cancelUrl property.
     */
    public void setCancelUrl(@jakarta.annotation.Nullable final String value) {
        this.cancelUrl = value;
    }
    /**
     * Sets the cardPrefillPreference property value. Controls how saved payment methods are handled. Options: &quot;always&quot; (always save), &quot;choice&quot; (customer chooses), &quot;none&quot; (never save). Defaults to product setting if not specified.
     * @param value Value to set for the cardPrefillPreference property.
     */
    public void setCardPrefillPreference(@jakarta.annotation.Nullable final PostCardPrefillPreference value) {
        this.cardPrefillPreference = value;
    }
    /**
     * Sets the collectBillingAddress property value. Whether to collect the customer billing address during checkout. Defaults to product setting if not specified.
     * @param value Value to set for the collectBillingAddress property.
     */
    public void setCollectBillingAddress(@jakarta.annotation.Nullable final Boolean value) {
        this.collectBillingAddress = value;
    }
    /**
     * Sets the collectShippingAddress property value. Whether to collect the customer shipping address during checkout. Defaults to product setting if not specified.
     * @param value Value to set for the collectShippingAddress property.
     */
    public void setCollectShippingAddress(@jakarta.annotation.Nullable final Boolean value) {
        this.collectShippingAddress = value;
    }
    /**
     * Sets the currency property value. The case-insensitive three-letter ISO 4217 currency code (e.g., USD, GBP, EUR). Input is normalized to canonical uppercase. If not provided the checkout will use geolocation. For geolocation to work all line item prices on the plan must have the same default currency.
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final PostCurrency value) {
        this.currency = value;
    }
    /**
     * Sets the discounts property value. A single Stripe coupon or promotion code to apply to the checkout session.
     * @param value Value to set for the discounts property.
     */
    public void setDiscounts(@jakarta.annotation.Nullable final java.util.List<PostDiscounts> value) {
        this.discounts = value;
    }
    /**
     * Sets the email property value. The email address of the customer. If the owner already exists in the system and does not have a Stripe email it will be used to either create or update the Stripe customer record.
     * @param value Value to set for the email property.
     */
    public void setEmail(@jakarta.annotation.Nullable final String value) {
        this.email = value;
    }
    /**
     * Sets the grantee property value. The unique identifier for the grantee who will receive access. Can be an individual grantee ID or a group ID (starting with grp_). If not provided, a new group will be created for the owner.
     * @param value Value to set for the grantee property.
     */
    public void setGrantee(@jakarta.annotation.Nullable final String value) {
        this.grantee = value;
    }
    /**
     * Sets the interval property value. The billing interval for recurring charges (e.g., month, year). Required for subscription mode. Set to null for one-time payments.
     * @param value Value to set for the interval property.
     */
    public void setInterval(@jakarta.annotation.Nullable final PostInterval value) {
        this.interval = value;
    }
    /**
     * Sets the intervalCount property value. The number of intervals between billings. For example, intervalCount of 3 with interval of month represents billing every 3 months.
     * @param value Value to set for the intervalCount property.
     */
    public void setIntervalCount(@jakarta.annotation.Nullable final Double value) {
        this.intervalCount = value;
    }
    /**
     * Sets the metadata property value. Optionally set config for each line item by using the line item slug as the key in the object.
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final ApiCheckoutPostMetadata value) {
        this.metadata = value;
    }
    /**
     * Sets the owner property value. The unique identifier for the owner who will purchase the subscription
     * @param value Value to set for the owner property.
     */
    public void setOwner(@jakarta.annotation.Nullable final String value) {
        this.owner = value;
    }
    /**
     * Sets the paymentMethodCollection property value. Whether a card is required at checkout. Applies only when trial days are set on the plan or in the checkout. `always` sets the card to be required, `if_required` sets the checkout to be cardless but cannot be used if any one-off line items are included on the plan. Defaults to the plan&apos;s product settings trial card behaviour.
     * @param value Value to set for the paymentMethodCollection property.
     */
    public void setPaymentMethodCollection(@jakarta.annotation.Nullable final PostPaymentMethodCollection value) {
        this.paymentMethodCollection = value;
    }
    /**
     * Sets the planId property value. The unique identifier of the plan to checkout
     * @param value Value to set for the planId property.
     */
    public void setPlanId(@jakarta.annotation.Nullable final String value) {
        this.planId = value;
    }
    /**
     * Sets the successUrl property value. The URL to redirect the customer to after successful payment. If not provided, falls back to the product default setting, then the Salable-hosted success page.
     * @param value Value to set for the successUrl property.
     */
    public void setSuccessUrl(@jakarta.annotation.Nullable final String value) {
        this.successUrl = value;
    }
    /**
     * Sets the trialPeriodDays property value. The number of days for the trial period on subscription. If not provided, falls back to the plan default trial period.
     * @param value Value to set for the trialPeriodDays property.
     */
    public void setTrialPeriodDays(@jakarta.annotation.Nullable final Double value) {
        this.trialPeriodDays = value;
    }
    /**
     * Composed type wrapper for classes {@link PostIntervalMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class PostInterval implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link PostIntervalMember1}
         */
        private PostIntervalMember1 postIntervalMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link PostInterval}
         */
        @jakarta.annotation.Nonnull
        public static PostInterval createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final PostInterval result = new PostInterval();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setPostIntervalMember1(new PostIntervalMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getPostIntervalMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getPostIntervalMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the Post_intervalMember1 property value. Composed type representation for type {@link PostIntervalMember1}
         * @return a {@link PostIntervalMember1}
         */
        @jakarta.annotation.Nullable
        public PostIntervalMember1 getPostIntervalMember1() {
            return this.postIntervalMember1;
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
            } else {
                writer.writeObjectValue(null, this.getPostIntervalMember1());
            }
        }
        /**
         * Sets the Post_intervalMember1 property value. Composed type representation for type {@link PostIntervalMember1}
         * @param value Value to set for the Post_intervalMember1 property.
         */
        public void setPostIntervalMember1(@jakarta.annotation.Nullable final PostIntervalMember1 value) {
            this.postIntervalMember1 = value;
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
