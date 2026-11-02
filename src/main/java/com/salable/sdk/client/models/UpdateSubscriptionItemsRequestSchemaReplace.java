package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class UpdateSubscriptionItemsRequestSchemaReplace implements Parsable {
    /**
     * Replace the specified plan with a different plan, preserving the existing grantee group.
     */
    private String action;
    /**
     * Per-line-item quantity overrides, keyed by line item slug. (Deprecated: line item IDs are also accepted for existing integrations; new integrations should use slugs.)
     */
    private UpdateSubscriptionItemsRequestSchemaMeta4 metadata;
    /**
     * The ID of the plan to replace the existing plan with.
     */
    private String newPlanId;
    /**
     * The ID of the plan to act on.
     */
    private String planId;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link UpdateSubscriptionItemsRequestSchemaReplace}
     */
    @jakarta.annotation.Nonnull
    public static UpdateSubscriptionItemsRequestSchemaReplace createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new UpdateSubscriptionItemsRequestSchemaReplace();
    }
    /**
     * Gets the action property value. Replace the specified plan with a different plan, preserving the existing grantee group.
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
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(UpdateSubscriptionItemsRequestSchemaMeta4::createFromDiscriminatorValue)); });
        deserializerMap.put("newPlanId", (n) -> { this.setNewPlanId(n.getStringValue()); });
        deserializerMap.put("planId", (n) -> { this.setPlanId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the metadata property value. Per-line-item quantity overrides, keyed by line item slug. (Deprecated: line item IDs are also accepted for existing integrations; new integrations should use slugs.)
     * @return a {@link UpdateSubscriptionItemsRequestSchemaMeta4}
     */
    @jakarta.annotation.Nullable
    public UpdateSubscriptionItemsRequestSchemaMeta4 getMetadata() {
        return this.metadata;
    }
    /**
     * Gets the newPlanId property value. The ID of the plan to replace the existing plan with.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNewPlanId() {
        return this.newPlanId;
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
        writer.writeObjectValue("metadata", this.getMetadata());
        writer.writeStringValue("newPlanId", this.getNewPlanId());
        writer.writeStringValue("planId", this.getPlanId());
    }
    /**
     * Sets the action property value. Replace the specified plan with a different plan, preserving the existing grantee group.
     * @param value Value to set for the action property.
     */
    public void setAction(@jakarta.annotation.Nullable final String value) {
        this.action = value;
    }
    /**
     * Sets the metadata property value. Per-line-item quantity overrides, keyed by line item slug. (Deprecated: line item IDs are also accepted for existing integrations; new integrations should use slugs.)
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final UpdateSubscriptionItemsRequestSchemaMeta4 value) {
        this.metadata = value;
    }
    /**
     * Sets the newPlanId property value. The ID of the plan to replace the existing plan with.
     * @param value Value to set for the newPlanId property.
     */
    public void setNewPlanId(@jakarta.annotation.Nullable final String value) {
        this.newPlanId = value;
    }
    /**
     * Sets the planId property value. The ID of the plan to act on.
     * @param value Value to set for the planId property.
     */
    public void setPlanId(@jakarta.annotation.Nullable final String value) {
        this.planId = value;
    }
}
