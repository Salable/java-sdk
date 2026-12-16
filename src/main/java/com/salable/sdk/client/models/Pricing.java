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
public class Pricing implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The price_details property
     */
    private PriceDetails priceDetails;
    /**
     * The type property
     */
    private String type;
    /**
     * The unit_amount_decimal property
     */
    private UntypedNode unitAmountDecimal;
    /**
     * Instantiates a new {@link Pricing} and sets the default values.
     */
    public Pricing() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link Pricing}
     */
    @jakarta.annotation.Nonnull
    public static Pricing createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new Pricing();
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
        deserializerMap.put("price_details", (n) -> { this.setPriceDetails(n.getObjectValue(PriceDetails::createFromDiscriminatorValue)); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        deserializerMap.put("unit_amount_decimal", (n) -> { this.setUnitAmountDecimal(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the price_details property value. The price_details property
     * @return a {@link PriceDetails}
     */
    @jakarta.annotation.Nullable
    public PriceDetails getPriceDetails() {
        return this.priceDetails;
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
     * Gets the unit_amount_decimal property value. The unit_amount_decimal property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getUnitAmountDecimal() {
        return this.unitAmountDecimal;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("price_details", this.getPriceDetails());
        writer.writeStringValue("type", this.getType());
        writer.writeObjectValue("unit_amount_decimal", this.getUnitAmountDecimal());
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
     * Sets the price_details property value. The price_details property
     * @param value Value to set for the price_details property.
     */
    public void setPriceDetails(@jakarta.annotation.Nullable final PriceDetails value) {
        this.priceDetails = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
    /**
     * Sets the unit_amount_decimal property value. The unit_amount_decimal property
     * @param value Value to set for the unit_amount_decimal property.
     */
    public void setUnitAmountDecimal(@jakarta.annotation.Nullable final UntypedNode value) {
        this.unitAmountDecimal = value;
    }
}
