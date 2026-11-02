package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CartItems implements Parsable {
    /**
     * The granteeId property
     */
    private String granteeId;
    /**
     * The id property
     */
    private String id;
    /**
     * The metadata property
     */
    private UpdateCartRequestSchemaCartItemsMetadata metadata;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CartItems}
     */
    @jakarta.annotation.Nonnull
    public static CartItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CartItems();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("granteeId", (n) -> { this.setGranteeId(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(UpdateCartRequestSchemaCartItemsMetadata::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the granteeId property value. The granteeId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getGranteeId() {
        return this.granteeId;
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
     * Gets the metadata property value. The metadata property
     * @return a {@link UpdateCartRequestSchemaCartItemsMetadata}
     */
    @jakarta.annotation.Nullable
    public UpdateCartRequestSchemaCartItemsMetadata getMetadata() {
        return this.metadata;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("granteeId", this.getGranteeId());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("metadata", this.getMetadata());
    }
    /**
     * Sets the granteeId property value. The granteeId property
     * @param value Value to set for the granteeId property.
     */
    public void setGranteeId(@jakarta.annotation.Nullable final String value) {
        this.granteeId = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final UpdateCartRequestSchemaCartItemsMetadata value) {
        this.metadata = value;
    }
}
