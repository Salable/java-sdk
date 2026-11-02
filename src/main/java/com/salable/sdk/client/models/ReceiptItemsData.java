package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ReceiptItemsData implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private String createdAt;
    /**
     * The id property
     */
    private String id;
    /**
     * The lineItem property
     */
    private LineItem lineItem;
    /**
     * The lineItemStripeProductId property
     */
    private String lineItemStripeProductId;
    /**
     * The organisation property
     */
    private String organisation;
    /**
     * The quantity property
     */
    private Integer quantity;
    /**
     * The receiptId property
     */
    private String receiptId;
    /**
     * The updatedAt property
     */
    private String updatedAt;
    /**
     * Instantiates a new {@link ReceiptItemsData} and sets the default values.
     */
    public ReceiptItemsData() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ReceiptItemsData}
     */
    @jakarta.annotation.Nonnull
    public static ReceiptItemsData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ReceiptItemsData();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("lineItem", (n) -> { this.setLineItem(n.getObjectValue(LineItem::createFromDiscriminatorValue)); });
        deserializerMap.put("lineItemStripeProductId", (n) -> { this.setLineItemStripeProductId(n.getStringValue()); });
        deserializerMap.put("organisation", (n) -> { this.setOrganisation(n.getStringValue()); });
        deserializerMap.put("quantity", (n) -> { this.setQuantity(n.getIntegerValue()); });
        deserializerMap.put("receiptId", (n) -> { this.setReceiptId(n.getStringValue()); });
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
     * Gets the lineItem property value. The lineItem property
     * @return a {@link LineItem}
     */
    @jakarta.annotation.Nullable
    public LineItem getLineItem() {
        return this.lineItem;
    }
    /**
     * Gets the lineItemStripeProductId property value. The lineItemStripeProductId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLineItemStripeProductId() {
        return this.lineItemStripeProductId;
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
     * Gets the quantity property value. The quantity property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getQuantity() {
        return this.quantity;
    }
    /**
     * Gets the receiptId property value. The receiptId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReceiptId() {
        return this.receiptId;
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
        writer.writeStringValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("lineItem", this.getLineItem());
        writer.writeStringValue("lineItemStripeProductId", this.getLineItemStripeProductId());
        writer.writeStringValue("organisation", this.getOrganisation());
        writer.writeIntegerValue("quantity", this.getQuantity());
        writer.writeStringValue("receiptId", this.getReceiptId());
        writer.writeStringValue("updatedAt", this.getUpdatedAt());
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
     * Sets the lineItem property value. The lineItem property
     * @param value Value to set for the lineItem property.
     */
    public void setLineItem(@jakarta.annotation.Nullable final LineItem value) {
        this.lineItem = value;
    }
    /**
     * Sets the lineItemStripeProductId property value. The lineItemStripeProductId property
     * @param value Value to set for the lineItemStripeProductId property.
     */
    public void setLineItemStripeProductId(@jakarta.annotation.Nullable final String value) {
        this.lineItemStripeProductId = value;
    }
    /**
     * Sets the organisation property value. The organisation property
     * @param value Value to set for the organisation property.
     */
    public void setOrganisation(@jakarta.annotation.Nullable final String value) {
        this.organisation = value;
    }
    /**
     * Sets the quantity property value. The quantity property
     * @param value Value to set for the quantity property.
     */
    public void setQuantity(@jakarta.annotation.Nullable final Integer value) {
        this.quantity = value;
    }
    /**
     * Sets the receiptId property value. The receiptId property
     * @param value Value to set for the receiptId property.
     */
    public void setReceiptId(@jakarta.annotation.Nullable final String value) {
        this.receiptId = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final String value) {
        this.updatedAt = value;
    }
}
