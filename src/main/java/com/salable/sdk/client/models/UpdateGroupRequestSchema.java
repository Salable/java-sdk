package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class UpdateGroupRequestSchema implements Parsable {
    /**
     * The grantees property
     */
    private java.util.List<UpdateGroupRequestSchemaGrantees> grantees;
    /**
     * Deprecated: this property is no longer required and will be removed in the next API version.
     * @deprecated
     * 
     */
    @Deprecated
    private String id;
    /**
     * The name property
     */
    private String name;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link UpdateGroupRequestSchema}
     */
    @jakarta.annotation.Nonnull
    public static UpdateGroupRequestSchema createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new UpdateGroupRequestSchema();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("grantees", (n) -> { this.setGrantees(n.getCollectionOfObjectValues(UpdateGroupRequestSchemaGrantees::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the grantees property value. The grantees property
     * @return a {@link java.util.List<UpdateGroupRequestSchemaGrantees>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<UpdateGroupRequestSchemaGrantees> getGrantees() {
        return this.grantees;
    }
    /**
     * Gets the id property value. Deprecated: this property is no longer required and will be removed in the next API version.
     * @return a {@link String}
     * @deprecated
     * 
     */
    @jakarta.annotation.Nullable
    @Deprecated
    public String getId() {
        return this.id;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("grantees", this.getGrantees());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("name", this.getName());
    }
    /**
     * Sets the grantees property value. The grantees property
     * @param value Value to set for the grantees property.
     */
    public void setGrantees(@jakarta.annotation.Nullable final java.util.List<UpdateGroupRequestSchemaGrantees> value) {
        this.grantees = value;
    }
    /**
     * Sets the id property value. Deprecated: this property is no longer required and will be removed in the next API version.
     * @param value Value to set for the id property.
     * @deprecated
     * 
     */
    @Deprecated
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
}
