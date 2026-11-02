package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class FilterOptions implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The currencies property
     */
    private java.util.List<String> currencies;
    /**
     * The intervals property
     */
    private java.util.List<Intervals> intervals;
    /**
     * Instantiates a new {@link FilterOptions} and sets the default values.
     */
    public FilterOptions() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link FilterOptions}
     */
    @jakarta.annotation.Nonnull
    public static FilterOptions createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new FilterOptions();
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
     * Gets the currencies property value. The currencies property
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getCurrencies() {
        return this.currencies;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("currencies", (n) -> { this.setCurrencies(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("intervals", (n) -> { this.setIntervals(n.getCollectionOfObjectValues(Intervals::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the intervals property value. The intervals property
     * @return a {@link java.util.List<Intervals>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Intervals> getIntervals() {
        return this.intervals;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfPrimitiveValues("currencies", this.getCurrencies());
        writer.writeCollectionOfObjectValues("intervals", this.getIntervals());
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
     * Sets the currencies property value. The currencies property
     * @param value Value to set for the currencies property.
     */
    public void setCurrencies(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.currencies = value;
    }
    /**
     * Sets the intervals property value. The intervals property
     * @param value Value to set for the intervals property.
     */
    public void setIntervals(@jakarta.annotation.Nullable final java.util.List<Intervals> value) {
        this.intervals = value;
    }
}
