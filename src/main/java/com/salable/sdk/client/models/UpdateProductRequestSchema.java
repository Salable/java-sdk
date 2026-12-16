package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class UpdateProductRequestSchema implements Parsable {
    /**
     * Whether the product is active. When `false`, the product and its plans will not be available for new subscriptions.
     */
    private Boolean isActive;
    /**
     * The name of the product.
     */
    private String name;
    /**
     * Product settings to update.
     */
    private UpdateProductRequestSchemaSettings settings;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link UpdateProductRequestSchema}
     */
    @jakarta.annotation.Nonnull
    public static UpdateProductRequestSchema createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new UpdateProductRequestSchema();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("isActive", (n) -> { this.setIsActive(n.getBooleanValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("settings", (n) -> { this.setSettings(n.getObjectValue(UpdateProductRequestSchemaSettings::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the isActive property value. Whether the product is active. When `false`, the product and its plans will not be available for new subscriptions.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsActive() {
        return this.isActive;
    }
    /**
     * Gets the name property value. The name of the product.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the settings property value. Product settings to update.
     * @return a {@link UpdateProductRequestSchemaSettings}
     */
    @jakarta.annotation.Nullable
    public UpdateProductRequestSchemaSettings getSettings() {
        return this.settings;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("isActive", this.getIsActive());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("settings", this.getSettings());
    }
    /**
     * Sets the isActive property value. Whether the product is active. When `false`, the product and its plans will not be available for new subscriptions.
     * @param value Value to set for the isActive property.
     */
    public void setIsActive(@jakarta.annotation.Nullable final Boolean value) {
        this.isActive = value;
    }
    /**
     * Sets the name property value. The name of the product.
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the settings property value. Product settings to update.
     * @param value Value to set for the settings property.
     */
    public void setSettings(@jakarta.annotation.Nullable final UpdateProductRequestSchemaSettings value) {
        this.settings = value;
    }
}
