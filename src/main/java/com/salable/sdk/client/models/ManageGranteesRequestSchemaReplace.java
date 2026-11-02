package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ManageGranteesRequestSchemaReplace implements Parsable {
    /**
     * The granteeId property
     */
    private String granteeId;
    /**
     * The name property
     */
    private String name;
    /**
     * The newGranteeId property
     */
    private String newGranteeId;
    /**
     * The type property
     */
    private String type;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ManageGranteesRequestSchemaReplace}
     */
    @jakarta.annotation.Nonnull
    public static ManageGranteesRequestSchemaReplace createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ManageGranteesRequestSchemaReplace();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("granteeId", (n) -> { this.setGranteeId(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("newGranteeId", (n) -> { this.setNewGranteeId(n.getStringValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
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
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the newGranteeId property value. The newGranteeId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNewGranteeId() {
        return this.newGranteeId;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("granteeId", this.getGranteeId());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("newGranteeId", this.getNewGranteeId());
        writer.writeStringValue("type", this.getType());
    }
    /**
     * Sets the granteeId property value. The granteeId property
     * @param value Value to set for the granteeId property.
     */
    public void setGranteeId(@jakarta.annotation.Nullable final String value) {
        this.granteeId = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the newGranteeId property value. The newGranteeId property
     * @param value Value to set for the newGranteeId property.
     */
    public void setNewGranteeId(@jakarta.annotation.Nullable final String value) {
        this.newGranteeId = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
}
