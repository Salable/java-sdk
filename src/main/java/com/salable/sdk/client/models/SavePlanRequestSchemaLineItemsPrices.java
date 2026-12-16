package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SavePlanRequestSchemaLineItemsPrices implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The archivedAt property
     */
    private OffsetDateTime archivedAt;
    /**
     * The currencyOptions property
     */
    private java.util.List<LineItemsPricesCurrencyOptions> currencyOptions;
    /**
     * The defaultCurrency property
     */
    private SavePlanRequestSchemaLineItemsPricesDefaultCurrency defaultCurrency;
    /**
     * The id property
     */
    private String id;
    /**
     * The interval property
     */
    private SavePlanRequestSchemaLineItemsPricesInterval interval;
    /**
     * The intervalCount property
     */
    private Double intervalCount;
    /**
     * Instantiates a new {@link SavePlanRequestSchemaLineItemsPrices} and sets the default values.
     */
    public SavePlanRequestSchemaLineItemsPrices() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SavePlanRequestSchemaLineItemsPrices}
     */
    @jakarta.annotation.Nonnull
    public static SavePlanRequestSchemaLineItemsPrices createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SavePlanRequestSchemaLineItemsPrices();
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
     * Gets the archivedAt property value. The archivedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getArchivedAt() {
        return this.archivedAt;
    }
    /**
     * Gets the currencyOptions property value. The currencyOptions property
     * @return a {@link java.util.List<LineItemsPricesCurrencyOptions>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<LineItemsPricesCurrencyOptions> getCurrencyOptions() {
        return this.currencyOptions;
    }
    /**
     * Gets the defaultCurrency property value. The defaultCurrency property
     * @return a {@link SavePlanRequestSchemaLineItemsPricesDefaultCurrency}
     */
    @jakarta.annotation.Nullable
    public SavePlanRequestSchemaLineItemsPricesDefaultCurrency getDefaultCurrency() {
        return this.defaultCurrency;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("archivedAt", (n) -> { this.setArchivedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("currencyOptions", (n) -> { this.setCurrencyOptions(n.getCollectionOfObjectValues(LineItemsPricesCurrencyOptions::createFromDiscriminatorValue)); });
        deserializerMap.put("defaultCurrency", (n) -> { this.setDefaultCurrency(n.getEnumValue(SavePlanRequestSchemaLineItemsPricesDefaultCurrency::forValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("interval", (n) -> { this.setInterval(n.getEnumValue(SavePlanRequestSchemaLineItemsPricesInterval::forValue)); });
        deserializerMap.put("intervalCount", (n) -> { this.setIntervalCount(n.getDoubleValue()); });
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
     * Gets the interval property value. The interval property
     * @return a {@link SavePlanRequestSchemaLineItemsPricesInterval}
     */
    @jakarta.annotation.Nullable
    public SavePlanRequestSchemaLineItemsPricesInterval getInterval() {
        return this.interval;
    }
    /**
     * Gets the intervalCount property value. The intervalCount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getIntervalCount() {
        return this.intervalCount;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("archivedAt", this.getArchivedAt());
        writer.writeCollectionOfObjectValues("currencyOptions", this.getCurrencyOptions());
        writer.writeEnumValue("defaultCurrency", this.getDefaultCurrency());
        writer.writeStringValue("id", this.getId());
        writer.writeEnumValue("interval", this.getInterval());
        writer.writeDoubleValue("intervalCount", this.getIntervalCount());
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
     * Sets the archivedAt property value. The archivedAt property
     * @param value Value to set for the archivedAt property.
     */
    public void setArchivedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.archivedAt = value;
    }
    /**
     * Sets the currencyOptions property value. The currencyOptions property
     * @param value Value to set for the currencyOptions property.
     */
    public void setCurrencyOptions(@jakarta.annotation.Nullable final java.util.List<LineItemsPricesCurrencyOptions> value) {
        this.currencyOptions = value;
    }
    /**
     * Sets the defaultCurrency property value. The defaultCurrency property
     * @param value Value to set for the defaultCurrency property.
     */
    public void setDefaultCurrency(@jakarta.annotation.Nullable final SavePlanRequestSchemaLineItemsPricesDefaultCurrency value) {
        this.defaultCurrency = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the interval property value. The interval property
     * @param value Value to set for the interval property.
     */
    public void setInterval(@jakarta.annotation.Nullable final SavePlanRequestSchemaLineItemsPricesInterval value) {
        this.interval = value;
    }
    /**
     * Sets the intervalCount property value. The intervalCount property
     * @param value Value to set for the intervalCount property.
     */
    public void setIntervalCount(@jakarta.annotation.Nullable final Double value) {
        this.intervalCount = value;
    }
}
