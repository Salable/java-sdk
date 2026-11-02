package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * The portal features to enable for this session.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class Features implements Parsable {
    /**
     * Enables a customer to update their personal information.
     */
    private CustomerUpdate customerUpdate;
    /**
     * Enables a customer to view their invoice history.
     */
    private InvoiceHistory invoiceHistory;
    /**
     * Enables a customer to update their payment card details.
     */
    private PaymentMethodUpdate paymentMethodUpdate;
    /**
     * Enables a customer to cancel their subscription.
     */
    private SubscriptionCancel subscriptionCancel;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link Features}
     */
    @jakarta.annotation.Nonnull
    public static Features createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new Features();
    }
    /**
     * Gets the customerUpdate property value. Enables a customer to update their personal information.
     * @return a {@link CustomerUpdate}
     */
    @jakarta.annotation.Nullable
    public CustomerUpdate getCustomerUpdate() {
        return this.customerUpdate;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("customerUpdate", (n) -> { this.setCustomerUpdate(n.getObjectValue(CustomerUpdate::createFromDiscriminatorValue)); });
        deserializerMap.put("invoiceHistory", (n) -> { this.setInvoiceHistory(n.getObjectValue(InvoiceHistory::createFromDiscriminatorValue)); });
        deserializerMap.put("paymentMethodUpdate", (n) -> { this.setPaymentMethodUpdate(n.getObjectValue(PaymentMethodUpdate::createFromDiscriminatorValue)); });
        deserializerMap.put("subscriptionCancel", (n) -> { this.setSubscriptionCancel(n.getObjectValue(SubscriptionCancel::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the invoiceHistory property value. Enables a customer to view their invoice history.
     * @return a {@link InvoiceHistory}
     */
    @jakarta.annotation.Nullable
    public InvoiceHistory getInvoiceHistory() {
        return this.invoiceHistory;
    }
    /**
     * Gets the paymentMethodUpdate property value. Enables a customer to update their payment card details.
     * @return a {@link PaymentMethodUpdate}
     */
    @jakarta.annotation.Nullable
    public PaymentMethodUpdate getPaymentMethodUpdate() {
        return this.paymentMethodUpdate;
    }
    /**
     * Gets the subscriptionCancel property value. Enables a customer to cancel their subscription.
     * @return a {@link SubscriptionCancel}
     */
    @jakarta.annotation.Nullable
    public SubscriptionCancel getSubscriptionCancel() {
        return this.subscriptionCancel;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("customerUpdate", this.getCustomerUpdate());
        writer.writeObjectValue("invoiceHistory", this.getInvoiceHistory());
        writer.writeObjectValue("paymentMethodUpdate", this.getPaymentMethodUpdate());
        writer.writeObjectValue("subscriptionCancel", this.getSubscriptionCancel());
    }
    /**
     * Sets the customerUpdate property value. Enables a customer to update their personal information.
     * @param value Value to set for the customerUpdate property.
     */
    public void setCustomerUpdate(@jakarta.annotation.Nullable final CustomerUpdate value) {
        this.customerUpdate = value;
    }
    /**
     * Sets the invoiceHistory property value. Enables a customer to view their invoice history.
     * @param value Value to set for the invoiceHistory property.
     */
    public void setInvoiceHistory(@jakarta.annotation.Nullable final InvoiceHistory value) {
        this.invoiceHistory = value;
    }
    /**
     * Sets the paymentMethodUpdate property value. Enables a customer to update their payment card details.
     * @param value Value to set for the paymentMethodUpdate property.
     */
    public void setPaymentMethodUpdate(@jakarta.annotation.Nullable final PaymentMethodUpdate value) {
        this.paymentMethodUpdate = value;
    }
    /**
     * Sets the subscriptionCancel property value. Enables a customer to cancel their subscription.
     * @param value Value to set for the subscriptionCancel property.
     */
    public void setSubscriptionCancel(@jakarta.annotation.Nullable final SubscriptionCancel value) {
        this.subscriptionCancel = value;
    }
}
