package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CreateGroupRequestSchema implements Parsable {
    /**
     * Create new or connect existing grantees to the group. To connect an existing grantee use it&apos;s granteeId value.
     */
    private java.util.List<CreateGroupRequestSchemaGrantees> grantees;
    /**
     * The name property
     */
    private String name;
    /**
     * An owner is the tenant a subscription, cart, receipt, or usage record belongs to. Usually a team, organization, or workspace ID, or the user ID for single-user products.
     */
    private String owner;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CreateGroupRequestSchema}
     */
    @jakarta.annotation.Nonnull
    public static CreateGroupRequestSchema createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CreateGroupRequestSchema();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("grantees", (n) -> { this.setGrantees(n.getCollectionOfObjectValues(CreateGroupRequestSchemaGrantees::createFromDiscriminatorValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("owner", (n) -> { this.setOwner(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the grantees property value. Create new or connect existing grantees to the group. To connect an existing grantee use it&apos;s granteeId value.
     * @return a {@link java.util.List<CreateGroupRequestSchemaGrantees>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CreateGroupRequestSchemaGrantees> getGrantees() {
        return this.grantees;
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
     * Gets the owner property value. An owner is the tenant a subscription, cart, receipt, or usage record belongs to. Usually a team, organization, or workspace ID, or the user ID for single-user products.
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
        writer.writeCollectionOfObjectValues("grantees", this.getGrantees());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("owner", this.getOwner());
    }
    /**
     * Sets the grantees property value. Create new or connect existing grantees to the group. To connect an existing grantee use it&apos;s granteeId value.
     * @param value Value to set for the grantees property.
     */
    public void setGrantees(@jakarta.annotation.Nullable final java.util.List<CreateGroupRequestSchemaGrantees> value) {
        this.grantees = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the owner property value. An owner is the tenant a subscription, cart, receipt, or usage record belongs to. Usually a team, organization, or workspace ID, or the user ID for single-user products.
     * @param value Value to set for the owner property.
     */
    public void setOwner(@jakarta.annotation.Nullable final String value) {
        this.owner = value;
    }
}
