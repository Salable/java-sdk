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
public class Parent implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The invoice_item_details property
     */
    private UntypedNode invoiceItemDetails;
    /**
     * The subscription_item_details property
     */
    private SubscriptionItemDetails subscriptionItemDetails;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link Parent} and sets the default values.
     */
    public Parent() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link Parent}
     */
    @jakarta.annotation.Nonnull
    public static Parent createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new Parent();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("invoice_item_details", (n) -> { this.setInvoiceItemDetails(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("subscription_item_details", (n) -> { this.setSubscriptionItemDetails(n.getObjectValue(SubscriptionItemDetails::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the invoice_item_details property value. The invoice_item_details property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getInvoiceItemDetails() {
        return this.invoiceItemDetails;
    }
    /**
     * Gets the subscription_item_details property value. The subscription_item_details property
     * @return a {@link SubscriptionItemDetails}
     */
    @jakarta.annotation.Nullable
    public SubscriptionItemDetails getSubscriptionItemDetails() {
        return this.subscriptionItemDetails;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("invoice_item_details", this.getInvoiceItemDetails());
        writer.writeObjectValue("subscription_item_details", this.getSubscriptionItemDetails());
        writer.writeStringValue("type", this.getType());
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
     * Sets the invoice_item_details property value. The invoice_item_details property
     * @param value Value to set for the invoice_item_details property.
     */
    public void setInvoiceItemDetails(@jakarta.annotation.Nullable final UntypedNode value) {
        this.invoiceItemDetails = value;
    }
    /**
     * Sets the subscription_item_details property value. The subscription_item_details property
     * @param value Value to set for the subscription_item_details property.
     */
    public void setSubscriptionItemDetails(@jakarta.annotation.Nullable final SubscriptionItemDetails value) {
        this.subscriptionItemDetails = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
}
