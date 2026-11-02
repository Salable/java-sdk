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
public class CreateOwnerPortalRequestSchemaFeatures implements Parsable {
    /**
     * Enables a customer to update their personal information.
     */
    private FeaturesCustomerUpdate customerUpdate;
    /**
     * Enables a customer to view their invoice history.
     */
    private FeaturesInvoiceHistory invoiceHistory;
    /**
     * Enables a customer to update their payment card details.
     */
    private FeaturesPaymentMethodUpdate paymentMethodUpdate;
    /**
     * Enables a customer to cancel their subscription.
     */
    private FeaturesSubscriptionCancel subscriptionCancel;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CreateOwnerPortalRequestSchemaFeatures}
     */
    @jakarta.annotation.Nonnull
    public static CreateOwnerPortalRequestSchemaFeatures createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CreateOwnerPortalRequestSchemaFeatures();
    }
    /**
     * Gets the customerUpdate property value. Enables a customer to update their personal information.
     * @return a {@link FeaturesCustomerUpdate}
     */
    @jakarta.annotation.Nullable
    public FeaturesCustomerUpdate getCustomerUpdate() {
        return this.customerUpdate;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("customerUpdate", (n) -> { this.setCustomerUpdate(n.getObjectValue(FeaturesCustomerUpdate::createFromDiscriminatorValue)); });
        deserializerMap.put("invoiceHistory", (n) -> { this.setInvoiceHistory(n.getObjectValue(FeaturesInvoiceHistory::createFromDiscriminatorValue)); });
        deserializerMap.put("paymentMethodUpdate", (n) -> { this.setPaymentMethodUpdate(n.getObjectValue(FeaturesPaymentMethodUpdate::createFromDiscriminatorValue)); });
        deserializerMap.put("subscriptionCancel", (n) -> { this.setSubscriptionCancel(n.getObjectValue(FeaturesSubscriptionCancel::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the invoiceHistory property value. Enables a customer to view their invoice history.
     * @return a {@link FeaturesInvoiceHistory}
     */
    @jakarta.annotation.Nullable
    public FeaturesInvoiceHistory getInvoiceHistory() {
        return this.invoiceHistory;
    }
    /**
     * Gets the paymentMethodUpdate property value. Enables a customer to update their payment card details.
     * @return a {@link FeaturesPaymentMethodUpdate}
     */
    @jakarta.annotation.Nullable
    public FeaturesPaymentMethodUpdate getPaymentMethodUpdate() {
        return this.paymentMethodUpdate;
    }
    /**
     * Gets the subscriptionCancel property value. Enables a customer to cancel their subscription.
     * @return a {@link FeaturesSubscriptionCancel}
     */
    @jakarta.annotation.Nullable
    public FeaturesSubscriptionCancel getSubscriptionCancel() {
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
    public void setCustomerUpdate(@jakarta.annotation.Nullable final FeaturesCustomerUpdate value) {
        this.customerUpdate = value;
    }
    /**
     * Sets the invoiceHistory property value. Enables a customer to view their invoice history.
     * @param value Value to set for the invoiceHistory property.
     */
    public void setInvoiceHistory(@jakarta.annotation.Nullable final FeaturesInvoiceHistory value) {
        this.invoiceHistory = value;
    }
    /**
     * Sets the paymentMethodUpdate property value. Enables a customer to update their payment card details.
     * @param value Value to set for the paymentMethodUpdate property.
     */
    public void setPaymentMethodUpdate(@jakarta.annotation.Nullable final FeaturesPaymentMethodUpdate value) {
        this.paymentMethodUpdate = value;
    }
    /**
     * Sets the subscriptionCancel property value. Enables a customer to cancel their subscription.
     * @param value Value to set for the subscriptionCancel property.
     */
    public void setSubscriptionCancel(@jakarta.annotation.Nullable final FeaturesSubscriptionCancel value) {
        this.subscriptionCancel = value;
    }
}
