package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class UpdateSubscriptionItemsRequestSchemaAdd implements Parsable {
    /**
     * Add a new plan to the subscription.
     */
    private String action;
    /**
     * Your internal identifier for the entity that will receive access to the added plan. When omitted, an empty group is created.
     */
    private String grantee;
    /**
     * Per-line-item quantity overrides, keyed by line item slug. (Deprecated: line item IDs are also accepted for existing integrations; new integrations should use slugs.)
     */
    private UpdateSubscriptionItemsRequestSchemaMeta2 metadata;
    /**
     * The ID of the plan to act on.
     */
    private String planId;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link UpdateSubscriptionItemsRequestSchemaAdd}
     */
    @jakarta.annotation.Nonnull
    public static UpdateSubscriptionItemsRequestSchemaAdd createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new UpdateSubscriptionItemsRequestSchemaAdd();
    }
    /**
     * Gets the action property value. Add a new plan to the subscription.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAction() {
        return this.action;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("action", (n) -> { this.setAction(n.getStringValue()); });
        deserializerMap.put("grantee", (n) -> { this.setGrantee(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(UpdateSubscriptionItemsRequestSchemaMeta2::createFromDiscriminatorValue)); });
        deserializerMap.put("planId", (n) -> { this.setPlanId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the grantee property value. Your internal identifier for the entity that will receive access to the added plan. When omitted, an empty group is created.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getGrantee() {
        return this.grantee;
    }
    /**
     * Gets the metadata property value. Per-line-item quantity overrides, keyed by line item slug. (Deprecated: line item IDs are also accepted for existing integrations; new integrations should use slugs.)
     * @return a {@link UpdateSubscriptionItemsRequestSchemaMeta2}
     */
    @jakarta.annotation.Nullable
    public UpdateSubscriptionItemsRequestSchemaMeta2 getMetadata() {
        return this.metadata;
    }
    /**
     * Gets the planId property value. The ID of the plan to act on.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPlanId() {
        return this.planId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("action", this.getAction());
        writer.writeStringValue("grantee", this.getGrantee());
        writer.writeObjectValue("metadata", this.getMetadata());
        writer.writeStringValue("planId", this.getPlanId());
    }
    /**
     * Sets the action property value. Add a new plan to the subscription.
     * @param value Value to set for the action property.
     */
    public void setAction(@jakarta.annotation.Nullable final String value) {
        this.action = value;
    }
    /**
     * Sets the grantee property value. Your internal identifier for the entity that will receive access to the added plan. When omitted, an empty group is created.
     * @param value Value to set for the grantee property.
     */
    public void setGrantee(@jakarta.annotation.Nullable final String value) {
        this.grantee = value;
    }
    /**
     * Sets the metadata property value. Per-line-item quantity overrides, keyed by line item slug. (Deprecated: line item IDs are also accepted for existing integrations; new integrations should use slugs.)
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final UpdateSubscriptionItemsRequestSchemaMeta2 value) {
        this.metadata = value;
    }
    /**
     * Sets the planId property value. The ID of the plan to act on.
     * @param value Value to set for the planId property.
     */
    public void setPlanId(@jakarta.annotation.Nullable final String value) {
        this.planId = value;
    }
}
