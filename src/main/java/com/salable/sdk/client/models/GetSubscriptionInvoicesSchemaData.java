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
public class GetSubscriptionInvoicesSchemaData implements AdditionalDataHolder, Parsable {
    /**
     * The account_country property
     */
    private String accountCountry;
    /**
     * The account_name property
     */
    private String accountName;
    /**
     * The account_tax_ids property
     */
    private UntypedNode accountTaxIds;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amount_due property
     */
    private Integer amountDue;
    /**
     * The amount_overpaid property
     */
    private Integer amountOverpaid;
    /**
     * The amount_paid property
     */
    private Integer amountPaid;
    /**
     * The amount_remaining property
     */
    private Integer amountRemaining;
    /**
     * The amount_shipping property
     */
    private Integer amountShipping;
    /**
     * The application property
     */
    private String application;
    /**
     * The application_fee_amount property
     */
    private UntypedNode applicationFeeAmount;
    /**
     * The attempt_count property
     */
    private Integer attemptCount;
    /**
     * The attempted property
     */
    private Boolean attempted;
    /**
     * The auto_advance property
     */
    private Boolean autoAdvance;
    /**
     * The automatically_finalizes_at property
     */
    private UntypedNode automaticallyFinalizesAt;
    /**
     * The automatic_tax property
     */
    private AutomaticTax automaticTax;
    /**
     * The billing_reason property
     */
    private String billingReason;
    /**
     * The charge property
     */
    private UntypedNode charge;
    /**
     * The collection_method property
     */
    private String collectionMethod;
    /**
     * The created property
     */
    private Integer created;
    /**
     * The currency property
     */
    private String currency;
    /**
     * The customer property
     */
    private String customer;
    /**
     * The customer_address property
     */
    private CustomerAddress customerAddress;
    /**
     * The customer_email property
     */
    private String customerEmail;
    /**
     * The customer_name property
     */
    private String customerName;
    /**
     * The customer_phone property
     */
    private UntypedNode customerPhone;
    /**
     * The customer_shipping property
     */
    private UntypedNode customerShipping;
    /**
     * The customer_tax_exempt property
     */
    private String customerTaxExempt;
    /**
     * The customer_tax_ids property
     */
    private UntypedNode customerTaxIds;
    /**
     * The custom_fields property
     */
    private UntypedNode customFields;
    /**
     * The default_payment_method property
     */
    private UntypedNode defaultPaymentMethod;
    /**
     * The default_source property
     */
    private UntypedNode defaultSource;
    /**
     * The default_tax_rates property
     */
    private UntypedNode defaultTaxRates;
    /**
     * The description property
     */
    private UntypedNode description;
    /**
     * The discount property
     */
    private UntypedNode discount;
    /**
     * The discounts property
     */
    private UntypedNode discounts;
    /**
     * The due_date property
     */
    private UntypedNode dueDate;
    /**
     * The effective_at property
     */
    private Integer effectiveAt;
    /**
     * The ending_balance property
     */
    private Integer endingBalance;
    /**
     * The footer property
     */
    private UntypedNode footer;
    /**
     * The from_invoice property
     */
    private UntypedNode fromInvoice;
    /**
     * The hosted_invoice_url property
     */
    private String hostedInvoiceUrl;
    /**
     * The id property
     */
    private String id;
    /**
     * The invoice_pdf property
     */
    private String invoicePdf;
    /**
     * The issuer property
     */
    private Issuer issuer;
    /**
     * The last_finalization_error property
     */
    private UntypedNode lastFinalizationError;
    /**
     * The latest_revision property
     */
    private UntypedNode latestRevision;
    /**
     * The lines property
     */
    private Lines lines;
    /**
     * The livemode property
     */
    private Boolean livemode;
    /**
     * The metadata property
     */
    private DataMetadata metadata;
    /**
     * The next_payment_attempt property
     */
    private UntypedNode nextPaymentAttempt;
    /**
     * The number property
     */
    private String number;
    /**
     * The object property
     */
    private String objectEscaped;
    /**
     * The on_behalf_of property
     */
    private UntypedNode onBehalfOf;
    /**
     * The paid property
     */
    private Boolean paid;
    /**
     * The paid_out_of_band property
     */
    private Boolean paidOutOfBand;
    /**
     * The parent property
     */
    private DataParent parent;
    /**
     * The payment_intent property
     */
    private UntypedNode paymentIntent;
    /**
     * The payment_settings property
     */
    private PaymentSettings paymentSettings;
    /**
     * The period_end property
     */
    private Integer periodEnd;
    /**
     * The period_start property
     */
    private Integer periodStart;
    /**
     * The post_payment_credit_notes_amount property
     */
    private Integer postPaymentCreditNotesAmount;
    /**
     * The pre_payment_credit_notes_amount property
     */
    private Integer prePaymentCreditNotesAmount;
    /**
     * The quote property
     */
    private UntypedNode quote;
    /**
     * The receipt_number property
     */
    private UntypedNode receiptNumber;
    /**
     * The rendering property
     */
    private UntypedNode rendering;
    /**
     * The shipping_cost property
     */
    private UntypedNode shippingCost;
    /**
     * The shipping_details property
     */
    private UntypedNode shippingDetails;
    /**
     * The starting_balance property
     */
    private Integer startingBalance;
    /**
     * The statement_descriptor property
     */
    private UntypedNode statementDescriptor;
    /**
     * The status property
     */
    private GetSubscriptionInvoicesSchemaDataStatus status;
    /**
     * The status_transitions property
     */
    private StatusTransitions statusTransitions;
    /**
     * The subscription property
     */
    private String subscription;
    /**
     * The subscription_details property
     */
    private DataSubscriptionDetails subscriptionDetails;
    /**
     * The subtotal property
     */
    private Integer subtotal;
    /**
     * The subtotal_excluding_tax property
     */
    private Integer subtotalExcludingTax;
    /**
     * The tax property
     */
    private UntypedNode tax;
    /**
     * The test_clock property
     */
    private UntypedNode testClock;
    /**
     * The total property
     */
    private Integer total;
    /**
     * The total_discount_amounts property
     */
    private UntypedNode totalDiscountAmounts;
    /**
     * The total_excluding_tax property
     */
    private Integer totalExcludingTax;
    /**
     * The total_pretax_credit_amounts property
     */
    private UntypedNode totalPretaxCreditAmounts;
    /**
     * The total_tax_amounts property
     */
    private UntypedNode totalTaxAmounts;
    /**
     * The total_taxes property
     */
    private UntypedNode totalTaxes;
    /**
     * The transfer_data property
     */
    private UntypedNode transferData;
    /**
     * The webhooks_delivered_at property
     */
    private Integer webhooksDeliveredAt;
    /**
     * Instantiates a new {@link GetSubscriptionInvoicesSchemaData} and sets the default values.
     */
    public GetSubscriptionInvoicesSchemaData() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link GetSubscriptionInvoicesSchemaData}
     */
    @jakarta.annotation.Nonnull
    public static GetSubscriptionInvoicesSchemaData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new GetSubscriptionInvoicesSchemaData();
    }
    /**
     * Gets the account_country property value. The account_country property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAccountCountry() {
        return this.accountCountry;
    }
    /**
     * Gets the account_name property value. The account_name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAccountName() {
        return this.accountName;
    }
    /**
     * Gets the account_tax_ids property value. The account_tax_ids property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getAccountTaxIds() {
        return this.accountTaxIds;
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
     * Gets the amount_due property value. The amount_due property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getAmountDue() {
        return this.amountDue;
    }
    /**
     * Gets the amount_overpaid property value. The amount_overpaid property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getAmountOverpaid() {
        return this.amountOverpaid;
    }
    /**
     * Gets the amount_paid property value. The amount_paid property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getAmountPaid() {
        return this.amountPaid;
    }
    /**
     * Gets the amount_remaining property value. The amount_remaining property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getAmountRemaining() {
        return this.amountRemaining;
    }
    /**
     * Gets the amount_shipping property value. The amount_shipping property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getAmountShipping() {
        return this.amountShipping;
    }
    /**
     * Gets the application property value. The application property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getApplication() {
        return this.application;
    }
    /**
     * Gets the application_fee_amount property value. The application_fee_amount property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getApplicationFeeAmount() {
        return this.applicationFeeAmount;
    }
    /**
     * Gets the attempt_count property value. The attempt_count property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getAttemptCount() {
        return this.attemptCount;
    }
    /**
     * Gets the attempted property value. The attempted property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAttempted() {
        return this.attempted;
    }
    /**
     * Gets the auto_advance property value. The auto_advance property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAutoAdvance() {
        return this.autoAdvance;
    }
    /**
     * Gets the automatically_finalizes_at property value. The automatically_finalizes_at property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getAutomaticallyFinalizesAt() {
        return this.automaticallyFinalizesAt;
    }
    /**
     * Gets the automatic_tax property value. The automatic_tax property
     * @return a {@link AutomaticTax}
     */
    @jakarta.annotation.Nullable
    public AutomaticTax getAutomaticTax() {
        return this.automaticTax;
    }
    /**
     * Gets the billing_reason property value. The billing_reason property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBillingReason() {
        return this.billingReason;
    }
    /**
     * Gets the charge property value. The charge property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getCharge() {
        return this.charge;
    }
    /**
     * Gets the collection_method property value. The collection_method property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCollectionMethod() {
        return this.collectionMethod;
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
     * Gets the customer property value. The customer property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomer() {
        return this.customer;
    }
    /**
     * Gets the customer_address property value. The customer_address property
     * @return a {@link CustomerAddress}
     */
    @jakarta.annotation.Nullable
    public CustomerAddress getCustomerAddress() {
        return this.customerAddress;
    }
    /**
     * Gets the customer_email property value. The customer_email property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerEmail() {
        return this.customerEmail;
    }
    /**
     * Gets the customer_name property value. The customer_name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerName() {
        return this.customerName;
    }
    /**
     * Gets the customer_phone property value. The customer_phone property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getCustomerPhone() {
        return this.customerPhone;
    }
    /**
     * Gets the customer_shipping property value. The customer_shipping property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getCustomerShipping() {
        return this.customerShipping;
    }
    /**
     * Gets the customer_tax_exempt property value. The customer_tax_exempt property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCustomerTaxExempt() {
        return this.customerTaxExempt;
    }
    /**
     * Gets the customer_tax_ids property value. The customer_tax_ids property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getCustomerTaxIds() {
        return this.customerTaxIds;
    }
    /**
     * Gets the custom_fields property value. The custom_fields property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getCustomFields() {
        return this.customFields;
    }
    /**
     * Gets the default_payment_method property value. The default_payment_method property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getDefaultPaymentMethod() {
        return this.defaultPaymentMethod;
    }
    /**
     * Gets the default_source property value. The default_source property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getDefaultSource() {
        return this.defaultSource;
    }
    /**
     * Gets the default_tax_rates property value. The default_tax_rates property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getDefaultTaxRates() {
        return this.defaultTaxRates;
    }
    /**
     * Gets the description property value. The description property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getDescription() {
        return this.description;
    }
    /**
     * Gets the discount property value. The discount property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getDiscount() {
        return this.discount;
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
     * Gets the due_date property value. The due_date property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getDueDate() {
        return this.dueDate;
    }
    /**
     * Gets the effective_at property value. The effective_at property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getEffectiveAt() {
        return this.effectiveAt;
    }
    /**
     * Gets the ending_balance property value. The ending_balance property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getEndingBalance() {
        return this.endingBalance;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(85);
        deserializerMap.put("account_country", (n) -> { this.setAccountCountry(n.getStringValue()); });
        deserializerMap.put("account_name", (n) -> { this.setAccountName(n.getStringValue()); });
        deserializerMap.put("account_tax_ids", (n) -> { this.setAccountTaxIds(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("amount_due", (n) -> { this.setAmountDue(n.getIntegerValue()); });
        deserializerMap.put("amount_overpaid", (n) -> { this.setAmountOverpaid(n.getIntegerValue()); });
        deserializerMap.put("amount_paid", (n) -> { this.setAmountPaid(n.getIntegerValue()); });
        deserializerMap.put("amount_remaining", (n) -> { this.setAmountRemaining(n.getIntegerValue()); });
        deserializerMap.put("amount_shipping", (n) -> { this.setAmountShipping(n.getIntegerValue()); });
        deserializerMap.put("application", (n) -> { this.setApplication(n.getStringValue()); });
        deserializerMap.put("application_fee_amount", (n) -> { this.setApplicationFeeAmount(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("attempt_count", (n) -> { this.setAttemptCount(n.getIntegerValue()); });
        deserializerMap.put("attempted", (n) -> { this.setAttempted(n.getBooleanValue()); });
        deserializerMap.put("auto_advance", (n) -> { this.setAutoAdvance(n.getBooleanValue()); });
        deserializerMap.put("automatically_finalizes_at", (n) -> { this.setAutomaticallyFinalizesAt(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("automatic_tax", (n) -> { this.setAutomaticTax(n.getObjectValue(AutomaticTax::createFromDiscriminatorValue)); });
        deserializerMap.put("billing_reason", (n) -> { this.setBillingReason(n.getStringValue()); });
        deserializerMap.put("charge", (n) -> { this.setCharge(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("collection_method", (n) -> { this.setCollectionMethod(n.getStringValue()); });
        deserializerMap.put("created", (n) -> { this.setCreated(n.getIntegerValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("customer", (n) -> { this.setCustomer(n.getStringValue()); });
        deserializerMap.put("customer_address", (n) -> { this.setCustomerAddress(n.getObjectValue(CustomerAddress::createFromDiscriminatorValue)); });
        deserializerMap.put("customer_email", (n) -> { this.setCustomerEmail(n.getStringValue()); });
        deserializerMap.put("customer_name", (n) -> { this.setCustomerName(n.getStringValue()); });
        deserializerMap.put("customer_phone", (n) -> { this.setCustomerPhone(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("customer_shipping", (n) -> { this.setCustomerShipping(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("customer_tax_exempt", (n) -> { this.setCustomerTaxExempt(n.getStringValue()); });
        deserializerMap.put("customer_tax_ids", (n) -> { this.setCustomerTaxIds(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("custom_fields", (n) -> { this.setCustomFields(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("default_payment_method", (n) -> { this.setDefaultPaymentMethod(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("default_source", (n) -> { this.setDefaultSource(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("default_tax_rates", (n) -> { this.setDefaultTaxRates(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("discount", (n) -> { this.setDiscount(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("discounts", (n) -> { this.setDiscounts(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("due_date", (n) -> { this.setDueDate(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("effective_at", (n) -> { this.setEffectiveAt(n.getIntegerValue()); });
        deserializerMap.put("ending_balance", (n) -> { this.setEndingBalance(n.getIntegerValue()); });
        deserializerMap.put("footer", (n) -> { this.setFooter(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("from_invoice", (n) -> { this.setFromInvoice(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("hosted_invoice_url", (n) -> { this.setHostedInvoiceUrl(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("invoice_pdf", (n) -> { this.setInvoicePdf(n.getStringValue()); });
        deserializerMap.put("issuer", (n) -> { this.setIssuer(n.getObjectValue(Issuer::createFromDiscriminatorValue)); });
        deserializerMap.put("last_finalization_error", (n) -> { this.setLastFinalizationError(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("latest_revision", (n) -> { this.setLatestRevision(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("lines", (n) -> { this.setLines(n.getObjectValue(Lines::createFromDiscriminatorValue)); });
        deserializerMap.put("livemode", (n) -> { this.setLivemode(n.getBooleanValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(DataMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("next_payment_attempt", (n) -> { this.setNextPaymentAttempt(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("number", (n) -> { this.setNumber(n.getStringValue()); });
        deserializerMap.put("object", (n) -> { this.setObject(n.getStringValue()); });
        deserializerMap.put("on_behalf_of", (n) -> { this.setOnBehalfOf(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("paid", (n) -> { this.setPaid(n.getBooleanValue()); });
        deserializerMap.put("paid_out_of_band", (n) -> { this.setPaidOutOfBand(n.getBooleanValue()); });
        deserializerMap.put("parent", (n) -> { this.setParent(n.getObjectValue(DataParent::createFromDiscriminatorValue)); });
        deserializerMap.put("payment_intent", (n) -> { this.setPaymentIntent(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("payment_settings", (n) -> { this.setPaymentSettings(n.getObjectValue(PaymentSettings::createFromDiscriminatorValue)); });
        deserializerMap.put("period_end", (n) -> { this.setPeriodEnd(n.getIntegerValue()); });
        deserializerMap.put("period_start", (n) -> { this.setPeriodStart(n.getIntegerValue()); });
        deserializerMap.put("post_payment_credit_notes_amount", (n) -> { this.setPostPaymentCreditNotesAmount(n.getIntegerValue()); });
        deserializerMap.put("pre_payment_credit_notes_amount", (n) -> { this.setPrePaymentCreditNotesAmount(n.getIntegerValue()); });
        deserializerMap.put("quote", (n) -> { this.setQuote(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("receipt_number", (n) -> { this.setReceiptNumber(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("rendering", (n) -> { this.setRendering(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("shipping_cost", (n) -> { this.setShippingCost(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("shipping_details", (n) -> { this.setShippingDetails(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("starting_balance", (n) -> { this.setStartingBalance(n.getIntegerValue()); });
        deserializerMap.put("statement_descriptor", (n) -> { this.setStatementDescriptor(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getObjectValue(GetSubscriptionInvoicesSchemaDataStatus::createFromDiscriminatorValue)); });
        deserializerMap.put("status_transitions", (n) -> { this.setStatusTransitions(n.getObjectValue(StatusTransitions::createFromDiscriminatorValue)); });
        deserializerMap.put("subscription", (n) -> { this.setSubscription(n.getStringValue()); });
        deserializerMap.put("subscription_details", (n) -> { this.setSubscriptionDetails(n.getObjectValue(DataSubscriptionDetails::createFromDiscriminatorValue)); });
        deserializerMap.put("subtotal", (n) -> { this.setSubtotal(n.getIntegerValue()); });
        deserializerMap.put("subtotal_excluding_tax", (n) -> { this.setSubtotalExcludingTax(n.getIntegerValue()); });
        deserializerMap.put("tax", (n) -> { this.setTax(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("test_clock", (n) -> { this.setTestClock(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("total", (n) -> { this.setTotal(n.getIntegerValue()); });
        deserializerMap.put("total_discount_amounts", (n) -> { this.setTotalDiscountAmounts(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("total_excluding_tax", (n) -> { this.setTotalExcludingTax(n.getIntegerValue()); });
        deserializerMap.put("total_pretax_credit_amounts", (n) -> { this.setTotalPretaxCreditAmounts(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("total_tax_amounts", (n) -> { this.setTotalTaxAmounts(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("total_taxes", (n) -> { this.setTotalTaxes(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("transfer_data", (n) -> { this.setTransferData(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("webhooks_delivered_at", (n) -> { this.setWebhooksDeliveredAt(n.getIntegerValue()); });
        return deserializerMap;
    }
    /**
     * Gets the footer property value. The footer property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getFooter() {
        return this.footer;
    }
    /**
     * Gets the from_invoice property value. The from_invoice property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getFromInvoice() {
        return this.fromInvoice;
    }
    /**
     * Gets the hosted_invoice_url property value. The hosted_invoice_url property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getHostedInvoiceUrl() {
        return this.hostedInvoiceUrl;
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
     * Gets the invoice_pdf property value. The invoice_pdf property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInvoicePdf() {
        return this.invoicePdf;
    }
    /**
     * Gets the issuer property value. The issuer property
     * @return a {@link Issuer}
     */
    @jakarta.annotation.Nullable
    public Issuer getIssuer() {
        return this.issuer;
    }
    /**
     * Gets the last_finalization_error property value. The last_finalization_error property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getLastFinalizationError() {
        return this.lastFinalizationError;
    }
    /**
     * Gets the latest_revision property value. The latest_revision property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getLatestRevision() {
        return this.latestRevision;
    }
    /**
     * Gets the lines property value. The lines property
     * @return a {@link Lines}
     */
    @jakarta.annotation.Nullable
    public Lines getLines() {
        return this.lines;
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
     * @return a {@link DataMetadata}
     */
    @jakarta.annotation.Nullable
    public DataMetadata getMetadata() {
        return this.metadata;
    }
    /**
     * Gets the next_payment_attempt property value. The next_payment_attempt property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getNextPaymentAttempt() {
        return this.nextPaymentAttempt;
    }
    /**
     * Gets the number property value. The number property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNumber() {
        return this.number;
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
     * Gets the on_behalf_of property value. The on_behalf_of property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getOnBehalfOf() {
        return this.onBehalfOf;
    }
    /**
     * Gets the paid property value. The paid property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPaid() {
        return this.paid;
    }
    /**
     * Gets the paid_out_of_band property value. The paid_out_of_band property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPaidOutOfBand() {
        return this.paidOutOfBand;
    }
    /**
     * Gets the parent property value. The parent property
     * @return a {@link DataParent}
     */
    @jakarta.annotation.Nullable
    public DataParent getParent() {
        return this.parent;
    }
    /**
     * Gets the payment_intent property value. The payment_intent property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getPaymentIntent() {
        return this.paymentIntent;
    }
    /**
     * Gets the payment_settings property value. The payment_settings property
     * @return a {@link PaymentSettings}
     */
    @jakarta.annotation.Nullable
    public PaymentSettings getPaymentSettings() {
        return this.paymentSettings;
    }
    /**
     * Gets the period_end property value. The period_end property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getPeriodEnd() {
        return this.periodEnd;
    }
    /**
     * Gets the period_start property value. The period_start property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getPeriodStart() {
        return this.periodStart;
    }
    /**
     * Gets the post_payment_credit_notes_amount property value. The post_payment_credit_notes_amount property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getPostPaymentCreditNotesAmount() {
        return this.postPaymentCreditNotesAmount;
    }
    /**
     * Gets the pre_payment_credit_notes_amount property value. The pre_payment_credit_notes_amount property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getPrePaymentCreditNotesAmount() {
        return this.prePaymentCreditNotesAmount;
    }
    /**
     * Gets the quote property value. The quote property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getQuote() {
        return this.quote;
    }
    /**
     * Gets the receipt_number property value. The receipt_number property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getReceiptNumber() {
        return this.receiptNumber;
    }
    /**
     * Gets the rendering property value. The rendering property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getRendering() {
        return this.rendering;
    }
    /**
     * Gets the shipping_cost property value. The shipping_cost property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getShippingCost() {
        return this.shippingCost;
    }
    /**
     * Gets the shipping_details property value. The shipping_details property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getShippingDetails() {
        return this.shippingDetails;
    }
    /**
     * Gets the starting_balance property value. The starting_balance property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getStartingBalance() {
        return this.startingBalance;
    }
    /**
     * Gets the statement_descriptor property value. The statement_descriptor property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getStatementDescriptor() {
        return this.statementDescriptor;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link GetSubscriptionInvoicesSchemaDataStatus}
     */
    @jakarta.annotation.Nullable
    public GetSubscriptionInvoicesSchemaDataStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the status_transitions property value. The status_transitions property
     * @return a {@link StatusTransitions}
     */
    @jakarta.annotation.Nullable
    public StatusTransitions getStatusTransitions() {
        return this.statusTransitions;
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
     * Gets the subscription_details property value. The subscription_details property
     * @return a {@link DataSubscriptionDetails}
     */
    @jakarta.annotation.Nullable
    public DataSubscriptionDetails getSubscriptionDetails() {
        return this.subscriptionDetails;
    }
    /**
     * Gets the subtotal property value. The subtotal property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getSubtotal() {
        return this.subtotal;
    }
    /**
     * Gets the subtotal_excluding_tax property value. The subtotal_excluding_tax property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getSubtotalExcludingTax() {
        return this.subtotalExcludingTax;
    }
    /**
     * Gets the tax property value. The tax property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getTax() {
        return this.tax;
    }
    /**
     * Gets the test_clock property value. The test_clock property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getTestClock() {
        return this.testClock;
    }
    /**
     * Gets the total property value. The total property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getTotal() {
        return this.total;
    }
    /**
     * Gets the total_discount_amounts property value. The total_discount_amounts property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getTotalDiscountAmounts() {
        return this.totalDiscountAmounts;
    }
    /**
     * Gets the total_excluding_tax property value. The total_excluding_tax property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getTotalExcludingTax() {
        return this.totalExcludingTax;
    }
    /**
     * Gets the total_pretax_credit_amounts property value. The total_pretax_credit_amounts property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getTotalPretaxCreditAmounts() {
        return this.totalPretaxCreditAmounts;
    }
    /**
     * Gets the total_tax_amounts property value. The total_tax_amounts property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getTotalTaxAmounts() {
        return this.totalTaxAmounts;
    }
    /**
     * Gets the total_taxes property value. The total_taxes property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getTotalTaxes() {
        return this.totalTaxes;
    }
    /**
     * Gets the transfer_data property value. The transfer_data property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getTransferData() {
        return this.transferData;
    }
    /**
     * Gets the webhooks_delivered_at property value. The webhooks_delivered_at property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getWebhooksDeliveredAt() {
        return this.webhooksDeliveredAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("account_country", this.getAccountCountry());
        writer.writeStringValue("account_name", this.getAccountName());
        writer.writeObjectValue("account_tax_ids", this.getAccountTaxIds());
        writer.writeIntegerValue("amount_due", this.getAmountDue());
        writer.writeIntegerValue("amount_overpaid", this.getAmountOverpaid());
        writer.writeIntegerValue("amount_paid", this.getAmountPaid());
        writer.writeIntegerValue("amount_remaining", this.getAmountRemaining());
        writer.writeIntegerValue("amount_shipping", this.getAmountShipping());
        writer.writeStringValue("application", this.getApplication());
        writer.writeObjectValue("application_fee_amount", this.getApplicationFeeAmount());
        writer.writeIntegerValue("attempt_count", this.getAttemptCount());
        writer.writeBooleanValue("attempted", this.getAttempted());
        writer.writeBooleanValue("auto_advance", this.getAutoAdvance());
        writer.writeObjectValue("automatically_finalizes_at", this.getAutomaticallyFinalizesAt());
        writer.writeObjectValue("automatic_tax", this.getAutomaticTax());
        writer.writeStringValue("billing_reason", this.getBillingReason());
        writer.writeObjectValue("charge", this.getCharge());
        writer.writeStringValue("collection_method", this.getCollectionMethod());
        writer.writeIntegerValue("created", this.getCreated());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeStringValue("customer", this.getCustomer());
        writer.writeObjectValue("customer_address", this.getCustomerAddress());
        writer.writeStringValue("customer_email", this.getCustomerEmail());
        writer.writeStringValue("customer_name", this.getCustomerName());
        writer.writeObjectValue("customer_phone", this.getCustomerPhone());
        writer.writeObjectValue("customer_shipping", this.getCustomerShipping());
        writer.writeStringValue("customer_tax_exempt", this.getCustomerTaxExempt());
        writer.writeObjectValue("customer_tax_ids", this.getCustomerTaxIds());
        writer.writeObjectValue("custom_fields", this.getCustomFields());
        writer.writeObjectValue("default_payment_method", this.getDefaultPaymentMethod());
        writer.writeObjectValue("default_source", this.getDefaultSource());
        writer.writeObjectValue("default_tax_rates", this.getDefaultTaxRates());
        writer.writeObjectValue("description", this.getDescription());
        writer.writeObjectValue("discount", this.getDiscount());
        writer.writeObjectValue("discounts", this.getDiscounts());
        writer.writeObjectValue("due_date", this.getDueDate());
        writer.writeIntegerValue("effective_at", this.getEffectiveAt());
        writer.writeIntegerValue("ending_balance", this.getEndingBalance());
        writer.writeObjectValue("footer", this.getFooter());
        writer.writeObjectValue("from_invoice", this.getFromInvoice());
        writer.writeStringValue("hosted_invoice_url", this.getHostedInvoiceUrl());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("invoice_pdf", this.getInvoicePdf());
        writer.writeObjectValue("issuer", this.getIssuer());
        writer.writeObjectValue("last_finalization_error", this.getLastFinalizationError());
        writer.writeObjectValue("latest_revision", this.getLatestRevision());
        writer.writeObjectValue("lines", this.getLines());
        writer.writeBooleanValue("livemode", this.getLivemode());
        writer.writeObjectValue("metadata", this.getMetadata());
        writer.writeObjectValue("next_payment_attempt", this.getNextPaymentAttempt());
        writer.writeStringValue("number", this.getNumber());
        writer.writeStringValue("object", this.getObject());
        writer.writeObjectValue("on_behalf_of", this.getOnBehalfOf());
        writer.writeBooleanValue("paid", this.getPaid());
        writer.writeBooleanValue("paid_out_of_band", this.getPaidOutOfBand());
        writer.writeObjectValue("parent", this.getParent());
        writer.writeObjectValue("payment_intent", this.getPaymentIntent());
        writer.writeObjectValue("payment_settings", this.getPaymentSettings());
        writer.writeIntegerValue("period_end", this.getPeriodEnd());
        writer.writeIntegerValue("period_start", this.getPeriodStart());
        writer.writeIntegerValue("post_payment_credit_notes_amount", this.getPostPaymentCreditNotesAmount());
        writer.writeIntegerValue("pre_payment_credit_notes_amount", this.getPrePaymentCreditNotesAmount());
        writer.writeObjectValue("quote", this.getQuote());
        writer.writeObjectValue("receipt_number", this.getReceiptNumber());
        writer.writeObjectValue("rendering", this.getRendering());
        writer.writeObjectValue("shipping_cost", this.getShippingCost());
        writer.writeObjectValue("shipping_details", this.getShippingDetails());
        writer.writeIntegerValue("starting_balance", this.getStartingBalance());
        writer.writeObjectValue("statement_descriptor", this.getStatementDescriptor());
        writer.writeObjectValue("status", this.getStatus());
        writer.writeObjectValue("status_transitions", this.getStatusTransitions());
        writer.writeStringValue("subscription", this.getSubscription());
        writer.writeObjectValue("subscription_details", this.getSubscriptionDetails());
        writer.writeIntegerValue("subtotal", this.getSubtotal());
        writer.writeIntegerValue("subtotal_excluding_tax", this.getSubtotalExcludingTax());
        writer.writeObjectValue("tax", this.getTax());
        writer.writeObjectValue("test_clock", this.getTestClock());
        writer.writeIntegerValue("total", this.getTotal());
        writer.writeObjectValue("total_discount_amounts", this.getTotalDiscountAmounts());
        writer.writeIntegerValue("total_excluding_tax", this.getTotalExcludingTax());
        writer.writeObjectValue("total_pretax_credit_amounts", this.getTotalPretaxCreditAmounts());
        writer.writeObjectValue("total_tax_amounts", this.getTotalTaxAmounts());
        writer.writeObjectValue("total_taxes", this.getTotalTaxes());
        writer.writeObjectValue("transfer_data", this.getTransferData());
        writer.writeIntegerValue("webhooks_delivered_at", this.getWebhooksDeliveredAt());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the account_country property value. The account_country property
     * @param value Value to set for the account_country property.
     */
    public void setAccountCountry(@jakarta.annotation.Nullable final String value) {
        this.accountCountry = value;
    }
    /**
     * Sets the account_name property value. The account_name property
     * @param value Value to set for the account_name property.
     */
    public void setAccountName(@jakarta.annotation.Nullable final String value) {
        this.accountName = value;
    }
    /**
     * Sets the account_tax_ids property value. The account_tax_ids property
     * @param value Value to set for the account_tax_ids property.
     */
    public void setAccountTaxIds(@jakarta.annotation.Nullable final UntypedNode value) {
        this.accountTaxIds = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the amount_due property value. The amount_due property
     * @param value Value to set for the amount_due property.
     */
    public void setAmountDue(@jakarta.annotation.Nullable final Integer value) {
        this.amountDue = value;
    }
    /**
     * Sets the amount_overpaid property value. The amount_overpaid property
     * @param value Value to set for the amount_overpaid property.
     */
    public void setAmountOverpaid(@jakarta.annotation.Nullable final Integer value) {
        this.amountOverpaid = value;
    }
    /**
     * Sets the amount_paid property value. The amount_paid property
     * @param value Value to set for the amount_paid property.
     */
    public void setAmountPaid(@jakarta.annotation.Nullable final Integer value) {
        this.amountPaid = value;
    }
    /**
     * Sets the amount_remaining property value. The amount_remaining property
     * @param value Value to set for the amount_remaining property.
     */
    public void setAmountRemaining(@jakarta.annotation.Nullable final Integer value) {
        this.amountRemaining = value;
    }
    /**
     * Sets the amount_shipping property value. The amount_shipping property
     * @param value Value to set for the amount_shipping property.
     */
    public void setAmountShipping(@jakarta.annotation.Nullable final Integer value) {
        this.amountShipping = value;
    }
    /**
     * Sets the application property value. The application property
     * @param value Value to set for the application property.
     */
    public void setApplication(@jakarta.annotation.Nullable final String value) {
        this.application = value;
    }
    /**
     * Sets the application_fee_amount property value. The application_fee_amount property
     * @param value Value to set for the application_fee_amount property.
     */
    public void setApplicationFeeAmount(@jakarta.annotation.Nullable final UntypedNode value) {
        this.applicationFeeAmount = value;
    }
    /**
     * Sets the attempt_count property value. The attempt_count property
     * @param value Value to set for the attempt_count property.
     */
    public void setAttemptCount(@jakarta.annotation.Nullable final Integer value) {
        this.attemptCount = value;
    }
    /**
     * Sets the attempted property value. The attempted property
     * @param value Value to set for the attempted property.
     */
    public void setAttempted(@jakarta.annotation.Nullable final Boolean value) {
        this.attempted = value;
    }
    /**
     * Sets the auto_advance property value. The auto_advance property
     * @param value Value to set for the auto_advance property.
     */
    public void setAutoAdvance(@jakarta.annotation.Nullable final Boolean value) {
        this.autoAdvance = value;
    }
    /**
     * Sets the automatically_finalizes_at property value. The automatically_finalizes_at property
     * @param value Value to set for the automatically_finalizes_at property.
     */
    public void setAutomaticallyFinalizesAt(@jakarta.annotation.Nullable final UntypedNode value) {
        this.automaticallyFinalizesAt = value;
    }
    /**
     * Sets the automatic_tax property value. The automatic_tax property
     * @param value Value to set for the automatic_tax property.
     */
    public void setAutomaticTax(@jakarta.annotation.Nullable final AutomaticTax value) {
        this.automaticTax = value;
    }
    /**
     * Sets the billing_reason property value. The billing_reason property
     * @param value Value to set for the billing_reason property.
     */
    public void setBillingReason(@jakarta.annotation.Nullable final String value) {
        this.billingReason = value;
    }
    /**
     * Sets the charge property value. The charge property
     * @param value Value to set for the charge property.
     */
    public void setCharge(@jakarta.annotation.Nullable final UntypedNode value) {
        this.charge = value;
    }
    /**
     * Sets the collection_method property value. The collection_method property
     * @param value Value to set for the collection_method property.
     */
    public void setCollectionMethod(@jakarta.annotation.Nullable final String value) {
        this.collectionMethod = value;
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
     * Sets the customer property value. The customer property
     * @param value Value to set for the customer property.
     */
    public void setCustomer(@jakarta.annotation.Nullable final String value) {
        this.customer = value;
    }
    /**
     * Sets the customer_address property value. The customer_address property
     * @param value Value to set for the customer_address property.
     */
    public void setCustomerAddress(@jakarta.annotation.Nullable final CustomerAddress value) {
        this.customerAddress = value;
    }
    /**
     * Sets the customer_email property value. The customer_email property
     * @param value Value to set for the customer_email property.
     */
    public void setCustomerEmail(@jakarta.annotation.Nullable final String value) {
        this.customerEmail = value;
    }
    /**
     * Sets the customer_name property value. The customer_name property
     * @param value Value to set for the customer_name property.
     */
    public void setCustomerName(@jakarta.annotation.Nullable final String value) {
        this.customerName = value;
    }
    /**
     * Sets the customer_phone property value. The customer_phone property
     * @param value Value to set for the customer_phone property.
     */
    public void setCustomerPhone(@jakarta.annotation.Nullable final UntypedNode value) {
        this.customerPhone = value;
    }
    /**
     * Sets the customer_shipping property value. The customer_shipping property
     * @param value Value to set for the customer_shipping property.
     */
    public void setCustomerShipping(@jakarta.annotation.Nullable final UntypedNode value) {
        this.customerShipping = value;
    }
    /**
     * Sets the customer_tax_exempt property value. The customer_tax_exempt property
     * @param value Value to set for the customer_tax_exempt property.
     */
    public void setCustomerTaxExempt(@jakarta.annotation.Nullable final String value) {
        this.customerTaxExempt = value;
    }
    /**
     * Sets the customer_tax_ids property value. The customer_tax_ids property
     * @param value Value to set for the customer_tax_ids property.
     */
    public void setCustomerTaxIds(@jakarta.annotation.Nullable final UntypedNode value) {
        this.customerTaxIds = value;
    }
    /**
     * Sets the custom_fields property value. The custom_fields property
     * @param value Value to set for the custom_fields property.
     */
    public void setCustomFields(@jakarta.annotation.Nullable final UntypedNode value) {
        this.customFields = value;
    }
    /**
     * Sets the default_payment_method property value. The default_payment_method property
     * @param value Value to set for the default_payment_method property.
     */
    public void setDefaultPaymentMethod(@jakarta.annotation.Nullable final UntypedNode value) {
        this.defaultPaymentMethod = value;
    }
    /**
     * Sets the default_source property value. The default_source property
     * @param value Value to set for the default_source property.
     */
    public void setDefaultSource(@jakarta.annotation.Nullable final UntypedNode value) {
        this.defaultSource = value;
    }
    /**
     * Sets the default_tax_rates property value. The default_tax_rates property
     * @param value Value to set for the default_tax_rates property.
     */
    public void setDefaultTaxRates(@jakarta.annotation.Nullable final UntypedNode value) {
        this.defaultTaxRates = value;
    }
    /**
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final UntypedNode value) {
        this.description = value;
    }
    /**
     * Sets the discount property value. The discount property
     * @param value Value to set for the discount property.
     */
    public void setDiscount(@jakarta.annotation.Nullable final UntypedNode value) {
        this.discount = value;
    }
    /**
     * Sets the discounts property value. The discounts property
     * @param value Value to set for the discounts property.
     */
    public void setDiscounts(@jakarta.annotation.Nullable final UntypedNode value) {
        this.discounts = value;
    }
    /**
     * Sets the due_date property value. The due_date property
     * @param value Value to set for the due_date property.
     */
    public void setDueDate(@jakarta.annotation.Nullable final UntypedNode value) {
        this.dueDate = value;
    }
    /**
     * Sets the effective_at property value. The effective_at property
     * @param value Value to set for the effective_at property.
     */
    public void setEffectiveAt(@jakarta.annotation.Nullable final Integer value) {
        this.effectiveAt = value;
    }
    /**
     * Sets the ending_balance property value. The ending_balance property
     * @param value Value to set for the ending_balance property.
     */
    public void setEndingBalance(@jakarta.annotation.Nullable final Integer value) {
        this.endingBalance = value;
    }
    /**
     * Sets the footer property value. The footer property
     * @param value Value to set for the footer property.
     */
    public void setFooter(@jakarta.annotation.Nullable final UntypedNode value) {
        this.footer = value;
    }
    /**
     * Sets the from_invoice property value. The from_invoice property
     * @param value Value to set for the from_invoice property.
     */
    public void setFromInvoice(@jakarta.annotation.Nullable final UntypedNode value) {
        this.fromInvoice = value;
    }
    /**
     * Sets the hosted_invoice_url property value. The hosted_invoice_url property
     * @param value Value to set for the hosted_invoice_url property.
     */
    public void setHostedInvoiceUrl(@jakarta.annotation.Nullable final String value) {
        this.hostedInvoiceUrl = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the invoice_pdf property value. The invoice_pdf property
     * @param value Value to set for the invoice_pdf property.
     */
    public void setInvoicePdf(@jakarta.annotation.Nullable final String value) {
        this.invoicePdf = value;
    }
    /**
     * Sets the issuer property value. The issuer property
     * @param value Value to set for the issuer property.
     */
    public void setIssuer(@jakarta.annotation.Nullable final Issuer value) {
        this.issuer = value;
    }
    /**
     * Sets the last_finalization_error property value. The last_finalization_error property
     * @param value Value to set for the last_finalization_error property.
     */
    public void setLastFinalizationError(@jakarta.annotation.Nullable final UntypedNode value) {
        this.lastFinalizationError = value;
    }
    /**
     * Sets the latest_revision property value. The latest_revision property
     * @param value Value to set for the latest_revision property.
     */
    public void setLatestRevision(@jakarta.annotation.Nullable final UntypedNode value) {
        this.latestRevision = value;
    }
    /**
     * Sets the lines property value. The lines property
     * @param value Value to set for the lines property.
     */
    public void setLines(@jakarta.annotation.Nullable final Lines value) {
        this.lines = value;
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
    public void setMetadata(@jakarta.annotation.Nullable final DataMetadata value) {
        this.metadata = value;
    }
    /**
     * Sets the next_payment_attempt property value. The next_payment_attempt property
     * @param value Value to set for the next_payment_attempt property.
     */
    public void setNextPaymentAttempt(@jakarta.annotation.Nullable final UntypedNode value) {
        this.nextPaymentAttempt = value;
    }
    /**
     * Sets the number property value. The number property
     * @param value Value to set for the number property.
     */
    public void setNumber(@jakarta.annotation.Nullable final String value) {
        this.number = value;
    }
    /**
     * Sets the object property value. The object property
     * @param value Value to set for the object property.
     */
    public void setObject(@jakarta.annotation.Nullable final String value) {
        this.objectEscaped = value;
    }
    /**
     * Sets the on_behalf_of property value. The on_behalf_of property
     * @param value Value to set for the on_behalf_of property.
     */
    public void setOnBehalfOf(@jakarta.annotation.Nullable final UntypedNode value) {
        this.onBehalfOf = value;
    }
    /**
     * Sets the paid property value. The paid property
     * @param value Value to set for the paid property.
     */
    public void setPaid(@jakarta.annotation.Nullable final Boolean value) {
        this.paid = value;
    }
    /**
     * Sets the paid_out_of_band property value. The paid_out_of_band property
     * @param value Value to set for the paid_out_of_band property.
     */
    public void setPaidOutOfBand(@jakarta.annotation.Nullable final Boolean value) {
        this.paidOutOfBand = value;
    }
    /**
     * Sets the parent property value. The parent property
     * @param value Value to set for the parent property.
     */
    public void setParent(@jakarta.annotation.Nullable final DataParent value) {
        this.parent = value;
    }
    /**
     * Sets the payment_intent property value. The payment_intent property
     * @param value Value to set for the payment_intent property.
     */
    public void setPaymentIntent(@jakarta.annotation.Nullable final UntypedNode value) {
        this.paymentIntent = value;
    }
    /**
     * Sets the payment_settings property value. The payment_settings property
     * @param value Value to set for the payment_settings property.
     */
    public void setPaymentSettings(@jakarta.annotation.Nullable final PaymentSettings value) {
        this.paymentSettings = value;
    }
    /**
     * Sets the period_end property value. The period_end property
     * @param value Value to set for the period_end property.
     */
    public void setPeriodEnd(@jakarta.annotation.Nullable final Integer value) {
        this.periodEnd = value;
    }
    /**
     * Sets the period_start property value. The period_start property
     * @param value Value to set for the period_start property.
     */
    public void setPeriodStart(@jakarta.annotation.Nullable final Integer value) {
        this.periodStart = value;
    }
    /**
     * Sets the post_payment_credit_notes_amount property value. The post_payment_credit_notes_amount property
     * @param value Value to set for the post_payment_credit_notes_amount property.
     */
    public void setPostPaymentCreditNotesAmount(@jakarta.annotation.Nullable final Integer value) {
        this.postPaymentCreditNotesAmount = value;
    }
    /**
     * Sets the pre_payment_credit_notes_amount property value. The pre_payment_credit_notes_amount property
     * @param value Value to set for the pre_payment_credit_notes_amount property.
     */
    public void setPrePaymentCreditNotesAmount(@jakarta.annotation.Nullable final Integer value) {
        this.prePaymentCreditNotesAmount = value;
    }
    /**
     * Sets the quote property value. The quote property
     * @param value Value to set for the quote property.
     */
    public void setQuote(@jakarta.annotation.Nullable final UntypedNode value) {
        this.quote = value;
    }
    /**
     * Sets the receipt_number property value. The receipt_number property
     * @param value Value to set for the receipt_number property.
     */
    public void setReceiptNumber(@jakarta.annotation.Nullable final UntypedNode value) {
        this.receiptNumber = value;
    }
    /**
     * Sets the rendering property value. The rendering property
     * @param value Value to set for the rendering property.
     */
    public void setRendering(@jakarta.annotation.Nullable final UntypedNode value) {
        this.rendering = value;
    }
    /**
     * Sets the shipping_cost property value. The shipping_cost property
     * @param value Value to set for the shipping_cost property.
     */
    public void setShippingCost(@jakarta.annotation.Nullable final UntypedNode value) {
        this.shippingCost = value;
    }
    /**
     * Sets the shipping_details property value. The shipping_details property
     * @param value Value to set for the shipping_details property.
     */
    public void setShippingDetails(@jakarta.annotation.Nullable final UntypedNode value) {
        this.shippingDetails = value;
    }
    /**
     * Sets the starting_balance property value. The starting_balance property
     * @param value Value to set for the starting_balance property.
     */
    public void setStartingBalance(@jakarta.annotation.Nullable final Integer value) {
        this.startingBalance = value;
    }
    /**
     * Sets the statement_descriptor property value. The statement_descriptor property
     * @param value Value to set for the statement_descriptor property.
     */
    public void setStatementDescriptor(@jakarta.annotation.Nullable final UntypedNode value) {
        this.statementDescriptor = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final GetSubscriptionInvoicesSchemaDataStatus value) {
        this.status = value;
    }
    /**
     * Sets the status_transitions property value. The status_transitions property
     * @param value Value to set for the status_transitions property.
     */
    public void setStatusTransitions(@jakarta.annotation.Nullable final StatusTransitions value) {
        this.statusTransitions = value;
    }
    /**
     * Sets the subscription property value. The subscription property
     * @param value Value to set for the subscription property.
     */
    public void setSubscription(@jakarta.annotation.Nullable final String value) {
        this.subscription = value;
    }
    /**
     * Sets the subscription_details property value. The subscription_details property
     * @param value Value to set for the subscription_details property.
     */
    public void setSubscriptionDetails(@jakarta.annotation.Nullable final DataSubscriptionDetails value) {
        this.subscriptionDetails = value;
    }
    /**
     * Sets the subtotal property value. The subtotal property
     * @param value Value to set for the subtotal property.
     */
    public void setSubtotal(@jakarta.annotation.Nullable final Integer value) {
        this.subtotal = value;
    }
    /**
     * Sets the subtotal_excluding_tax property value. The subtotal_excluding_tax property
     * @param value Value to set for the subtotal_excluding_tax property.
     */
    public void setSubtotalExcludingTax(@jakarta.annotation.Nullable final Integer value) {
        this.subtotalExcludingTax = value;
    }
    /**
     * Sets the tax property value. The tax property
     * @param value Value to set for the tax property.
     */
    public void setTax(@jakarta.annotation.Nullable final UntypedNode value) {
        this.tax = value;
    }
    /**
     * Sets the test_clock property value. The test_clock property
     * @param value Value to set for the test_clock property.
     */
    public void setTestClock(@jakarta.annotation.Nullable final UntypedNode value) {
        this.testClock = value;
    }
    /**
     * Sets the total property value. The total property
     * @param value Value to set for the total property.
     */
    public void setTotal(@jakarta.annotation.Nullable final Integer value) {
        this.total = value;
    }
    /**
     * Sets the total_discount_amounts property value. The total_discount_amounts property
     * @param value Value to set for the total_discount_amounts property.
     */
    public void setTotalDiscountAmounts(@jakarta.annotation.Nullable final UntypedNode value) {
        this.totalDiscountAmounts = value;
    }
    /**
     * Sets the total_excluding_tax property value. The total_excluding_tax property
     * @param value Value to set for the total_excluding_tax property.
     */
    public void setTotalExcludingTax(@jakarta.annotation.Nullable final Integer value) {
        this.totalExcludingTax = value;
    }
    /**
     * Sets the total_pretax_credit_amounts property value. The total_pretax_credit_amounts property
     * @param value Value to set for the total_pretax_credit_amounts property.
     */
    public void setTotalPretaxCreditAmounts(@jakarta.annotation.Nullable final UntypedNode value) {
        this.totalPretaxCreditAmounts = value;
    }
    /**
     * Sets the total_tax_amounts property value. The total_tax_amounts property
     * @param value Value to set for the total_tax_amounts property.
     */
    public void setTotalTaxAmounts(@jakarta.annotation.Nullable final UntypedNode value) {
        this.totalTaxAmounts = value;
    }
    /**
     * Sets the total_taxes property value. The total_taxes property
     * @param value Value to set for the total_taxes property.
     */
    public void setTotalTaxes(@jakarta.annotation.Nullable final UntypedNode value) {
        this.totalTaxes = value;
    }
    /**
     * Sets the transfer_data property value. The transfer_data property
     * @param value Value to set for the transfer_data property.
     */
    public void setTransferData(@jakarta.annotation.Nullable final UntypedNode value) {
        this.transferData = value;
    }
    /**
     * Sets the webhooks_delivered_at property value. The webhooks_delivered_at property
     * @param value Value to set for the webhooks_delivered_at property.
     */
    public void setWebhooksDeliveredAt(@jakarta.annotation.Nullable final Integer value) {
        this.webhooksDeliveredAt = value;
    }
    /**
     * Composed type wrapper for classes {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class GetSubscriptionInvoicesSchemaDataStatus implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link GetSubscriptionInvoicesSchemaDataStatus}
         */
        @jakarta.annotation.Nonnull
        public static GetSubscriptionInvoicesSchemaDataStatus createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final GetSubscriptionInvoicesSchemaDataStatus result = new GetSubscriptionInvoicesSchemaDataStatus();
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
