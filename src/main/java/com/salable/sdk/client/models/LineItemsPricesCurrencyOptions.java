package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class LineItemsPricesCurrencyOptions implements Parsable {
    /**
     * The currency property
     */
    private LineItemsPricesCurrencyOptionsCurrency currency;
    /**
     * The id property
     */
    private String id;
    /**
     * The tiers property
     */
    private java.util.List<CurrencyOptionsTiers> tiers;
    /**
     * The unitAmount property
     */
    private Double unitAmount;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link LineItemsPricesCurrencyOptions}
     */
    @jakarta.annotation.Nonnull
    public static LineItemsPricesCurrencyOptions createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new LineItemsPricesCurrencyOptions();
    }
    /**
     * Gets the currency property value. The currency property
     * @return a {@link LineItemsPricesCurrencyOptionsCurrency}
     */
    @jakarta.annotation.Nullable
    public LineItemsPricesCurrencyOptionsCurrency getCurrency() {
        return this.currency;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getEnumValue(LineItemsPricesCurrencyOptionsCurrency::forValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("tiers", (n) -> { this.setTiers(n.getCollectionOfObjectValues(CurrencyOptionsTiers::createFromDiscriminatorValue)); });
        deserializerMap.put("unitAmount", (n) -> { this.setUnitAmount(n.getDoubleValue()); });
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
     * Gets the tiers property value. The tiers property
     * @return a {@link java.util.List<CurrencyOptionsTiers>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CurrencyOptionsTiers> getTiers() {
        return this.tiers;
    }
    /**
     * Gets the unitAmount property value. The unitAmount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getUnitAmount() {
        return this.unitAmount;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("currency", this.getCurrency());
        writer.writeStringValue("id", this.getId());
        writer.writeCollectionOfObjectValues("tiers", this.getTiers());
        writer.writeDoubleValue("unitAmount", this.getUnitAmount());
    }
    /**
     * Sets the currency property value. The currency property
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final LineItemsPricesCurrencyOptionsCurrency value) {
        this.currency = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the tiers property value. The tiers property
     * @param value Value to set for the tiers property.
     */
    public void setTiers(@jakarta.annotation.Nullable final java.util.List<CurrencyOptionsTiers> value) {
        this.tiers = value;
    }
    /**
     * Sets the unitAmount property value. The unitAmount property
     * @param value Value to set for the unitAmount property.
     */
    public void setUnitAmount(@jakarta.annotation.Nullable final Double value) {
        this.unitAmount = value;
    }
}
