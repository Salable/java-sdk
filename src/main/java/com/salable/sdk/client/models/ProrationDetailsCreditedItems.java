package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ProrationDetailsCreditedItems implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The invoice property
     */
    private String invoice;
    /**
     * The invoice_line_items property
     */
    private java.util.List<String> invoiceLineItems;
    /**
     * Instantiates a new {@link ProrationDetailsCreditedItems} and sets the default values.
     */
    public ProrationDetailsCreditedItems() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ProrationDetailsCreditedItems}
     */
    @jakarta.annotation.Nonnull
    public static ProrationDetailsCreditedItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ProrationDetailsCreditedItems();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("invoice", (n) -> { this.setInvoice(n.getStringValue()); });
        deserializerMap.put("invoice_line_items", (n) -> { this.setInvoiceLineItems(n.getCollectionOfPrimitiveValues(String.class)); });
        return deserializerMap;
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
     * Gets the invoice_line_items property value. The invoice_line_items property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getInvoiceLineItems() {
        return this.invoiceLineItems;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("invoice", this.getInvoice());
        writer.writeCollectionOfPrimitiveValues("invoice_line_items", this.getInvoiceLineItems());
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
     * Sets the invoice property value. The invoice property
     * @param value Value to set for the invoice property.
     */
    public void setInvoice(@jakarta.annotation.Nullable final String value) {
        this.invoice = value;
    }
    /**
     * Sets the invoice_line_items property value. The invoice_line_items property
     * @param value Value to set for the invoice_line_items property.
     */
    public void setInvoiceLineItems(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.invoiceLineItems = value;
    }
}
