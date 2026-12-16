package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SubscriptionItemDetails implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The invoice_item property
     */
    private String invoiceItem;
    /**
     * The proration property
     */
    private Boolean proration;
    /**
     * The proration_details property
     */
    private ProrationDetails prorationDetails;
    /**
     * The subscription property
     */
    private String subscription;
    /**
     * The subscription_item property
     */
    private String subscriptionItem;
    /**
     * Instantiates a new {@link SubscriptionItemDetails} and sets the default values.
     */
    public SubscriptionItemDetails() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SubscriptionItemDetails}
     */
    @jakarta.annotation.Nonnull
    public static SubscriptionItemDetails createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SubscriptionItemDetails();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("invoice_item", (n) -> { this.setInvoiceItem(n.getStringValue()); });
        deserializerMap.put("proration", (n) -> { this.setProration(n.getBooleanValue()); });
        deserializerMap.put("proration_details", (n) -> { this.setProrationDetails(n.getObjectValue(ProrationDetails::createFromDiscriminatorValue)); });
        deserializerMap.put("subscription", (n) -> { this.setSubscription(n.getStringValue()); });
        deserializerMap.put("subscription_item", (n) -> { this.setSubscriptionItem(n.getStringValue()); });
        return deserializerMap;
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
     * Gets the proration property value. The proration property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getProration() {
        return this.proration;
    }
    /**
     * Gets the proration_details property value. The proration_details property
     * @return a {@link ProrationDetails}
     */
    @jakarta.annotation.Nullable
    public ProrationDetails getProrationDetails() {
        return this.prorationDetails;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("invoice_item", this.getInvoiceItem());
        writer.writeBooleanValue("proration", this.getProration());
        writer.writeObjectValue("proration_details", this.getProrationDetails());
        writer.writeStringValue("subscription", this.getSubscription());
        writer.writeStringValue("subscription_item", this.getSubscriptionItem());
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
     * Sets the invoice_item property value. The invoice_item property
     * @param value Value to set for the invoice_item property.
     */
    public void setInvoiceItem(@jakarta.annotation.Nullable final String value) {
        this.invoiceItem = value;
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
    public void setProrationDetails(@jakarta.annotation.Nullable final ProrationDetails value) {
        this.prorationDetails = value;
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
}
