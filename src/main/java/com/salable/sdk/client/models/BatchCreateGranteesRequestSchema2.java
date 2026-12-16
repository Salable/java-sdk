package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BatchCreateGranteesRequestSchema2 implements Parsable {
    /**
     * The ID of the entity receiving access in your system, like a user ID or workspace ID.
     */
    private String granteeId;
    /**
     * A readable name to identify the grantee.
     */
    private String name;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link BatchCreateGranteesRequestSchema2}
     */
    @jakarta.annotation.Nonnull
    public static BatchCreateGranteesRequestSchema2 createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new BatchCreateGranteesRequestSchema2();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("granteeId", (n) -> { this.setGranteeId(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the granteeId property value. The ID of the entity receiving access in your system, like a user ID or workspace ID.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getGranteeId() {
        return this.granteeId;
    }
    /**
     * Gets the name property value. A readable name to identify the grantee.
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
        writer.writeStringValue("granteeId", this.getGranteeId());
        writer.writeStringValue("name", this.getName());
    }
    /**
     * Sets the granteeId property value. The ID of the entity receiving access in your system, like a user ID or workspace ID.
     * @param value Value to set for the granteeId property.
     */
    public void setGranteeId(@jakarta.annotation.Nullable final String value) {
        this.granteeId = value;
    }
    /**
     * Sets the name property value. A readable name to identify the grantee.
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
}
