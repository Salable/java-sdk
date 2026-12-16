package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class Records implements Parsable {
    /**
     * The expiresAt property
     */
    private String expiresAt;
    /**
     * The recordId property
     */
    private String recordId;
    /**
     * The remaining property
     */
    private Double remaining;
    /**
     * The source property
     */
    private RecordsSource source;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link Records}
     */
    @jakarta.annotation.Nonnull
    public static Records createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new Records();
    }
    /**
     * Gets the expiresAt property value. The expiresAt property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExpiresAt() {
        return this.expiresAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("expiresAt", (n) -> { this.setExpiresAt(n.getStringValue()); });
        deserializerMap.put("recordId", (n) -> { this.setRecordId(n.getStringValue()); });
        deserializerMap.put("remaining", (n) -> { this.setRemaining(n.getDoubleValue()); });
        deserializerMap.put("source", (n) -> { this.setSource(n.getObjectValue(RecordsSource::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the recordId property value. The recordId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRecordId() {
        return this.recordId;
    }
    /**
     * Gets the remaining property value. The remaining property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getRemaining() {
        return this.remaining;
    }
    /**
     * Gets the source property value. The source property
     * @return a {@link RecordsSource}
     */
    @jakarta.annotation.Nullable
    public RecordsSource getSource() {
        return this.source;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("expiresAt", this.getExpiresAt());
        writer.writeStringValue("recordId", this.getRecordId());
        writer.writeDoubleValue("remaining", this.getRemaining());
        writer.writeObjectValue("source", this.getSource());
    }
    /**
     * Sets the expiresAt property value. The expiresAt property
     * @param value Value to set for the expiresAt property.
     */
    public void setExpiresAt(@jakarta.annotation.Nullable final String value) {
        this.expiresAt = value;
    }
    /**
     * Sets the recordId property value. The recordId property
     * @param value Value to set for the recordId property.
     */
    public void setRecordId(@jakarta.annotation.Nullable final String value) {
        this.recordId = value;
    }
    /**
     * Sets the remaining property value. The remaining property
     * @param value Value to set for the remaining property.
     */
    public void setRemaining(@jakarta.annotation.Nullable final Double value) {
        this.remaining = value;
    }
    /**
     * Sets the source property value. The source property
     * @param value Value to set for the source property.
     */
    public void setSource(@jakarta.annotation.Nullable final RecordsSource value) {
        this.source = value;
    }
}
