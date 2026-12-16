package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class RecordUsageRequestSchema implements Parsable {
    /**
     * The increment property
     */
    private Integer increment;
    /**
     * The meterSlug property
     */
    private String meterSlug;
    /**
     * Owner value to record usage for.
     */
    private String owner;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link RecordUsageRequestSchema}
     */
    @jakarta.annotation.Nonnull
    public static RecordUsageRequestSchema createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new RecordUsageRequestSchema();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("increment", (n) -> { this.setIncrement(n.getIntegerValue()); });
        deserializerMap.put("meterSlug", (n) -> { this.setMeterSlug(n.getStringValue()); });
        deserializerMap.put("owner", (n) -> { this.setOwner(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the increment property value. The increment property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getIncrement() {
        return this.increment;
    }
    /**
     * Gets the meterSlug property value. The meterSlug property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMeterSlug() {
        return this.meterSlug;
    }
    /**
     * Gets the owner property value. Owner value to record usage for.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOwner() {
        return this.owner;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("increment", this.getIncrement());
        writer.writeStringValue("meterSlug", this.getMeterSlug());
        writer.writeStringValue("owner", this.getOwner());
    }
    /**
     * Sets the increment property value. The increment property
     * @param value Value to set for the increment property.
     */
    public void setIncrement(@jakarta.annotation.Nullable final Integer value) {
        this.increment = value;
    }
    /**
     * Sets the meterSlug property value. The meterSlug property
     * @param value Value to set for the meterSlug property.
     */
    public void setMeterSlug(@jakarta.annotation.Nullable final String value) {
        this.meterSlug = value;
    }
    /**
     * Sets the owner property value. Owner value to record usage for.
     * @param value Value to set for the owner property.
     */
    public void setOwner(@jakarta.annotation.Nullable final String value) {
        this.owner = value;
    }
}
