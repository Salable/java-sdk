package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CurrencyOptionsTiers implements Parsable {
    /**
     * The flatAmount property
     */
    private Double flatAmount;
    /**
     * The id property
     */
    private String id;
    /**
     * The unitAmount property
     */
    private Double unitAmount;
    /**
     * The upTo property
     */
    private String upTo;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CurrencyOptionsTiers}
     */
    @jakarta.annotation.Nonnull
    public static CurrencyOptionsTiers createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CurrencyOptionsTiers();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("flatAmount", (n) -> { this.setFlatAmount(n.getDoubleValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("unitAmount", (n) -> { this.setUnitAmount(n.getDoubleValue()); });
        deserializerMap.put("upTo", (n) -> { this.setUpTo(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the flatAmount property value. The flatAmount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getFlatAmount() {
        return this.flatAmount;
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
     * Gets the unitAmount property value. The unitAmount property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getUnitAmount() {
        return this.unitAmount;
    }
    /**
     * Gets the upTo property value. The upTo property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUpTo() {
        return this.upTo;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("flatAmount", this.getFlatAmount());
        writer.writeStringValue("id", this.getId());
        writer.writeDoubleValue("unitAmount", this.getUnitAmount());
        writer.writeStringValue("upTo", this.getUpTo());
    }
    /**
     * Sets the flatAmount property value. The flatAmount property
     * @param value Value to set for the flatAmount property.
     */
    public void setFlatAmount(@jakarta.annotation.Nullable final Double value) {
        this.flatAmount = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the unitAmount property value. The unitAmount property
     * @param value Value to set for the unitAmount property.
     */
    public void setUnitAmount(@jakarta.annotation.Nullable final Double value) {
        this.unitAmount = value;
    }
    /**
     * Sets the upTo property value. The upTo property
     * @param value Value to set for the upTo property.
     */
    public void setUpTo(@jakarta.annotation.Nullable final String value) {
        this.upTo = value;
    }
}
