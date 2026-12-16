package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PostPlans implements Parsable {
    /**
     * A grantee is any entity that receives access to features or entitlements through a Subscription. These can represent users, teams, projects, boards, workspaces, or any other entity in your application that needs feature access.
     */
    private String grantee;
    /**
     * Per-line-item quantity overrides, keyed by line item slug. Only applicable to non-metered line items with a maxQuantity more than 1.
     */
    private PostPlansMetadata metadata;
    /**
     * The ID of the plan to subscribe to.
     */
    private String planId;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PostPlans}
     */
    @jakarta.annotation.Nonnull
    public static PostPlans createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PostPlans();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("grantee", (n) -> { this.setGrantee(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(PostPlansMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("planId", (n) -> { this.setPlanId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the grantee property value. A grantee is any entity that receives access to features or entitlements through a Subscription. These can represent users, teams, projects, boards, workspaces, or any other entity in your application that needs feature access.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getGrantee() {
        return this.grantee;
    }
    /**
     * Gets the metadata property value. Per-line-item quantity overrides, keyed by line item slug. Only applicable to non-metered line items with a maxQuantity more than 1.
     * @return a {@link PostPlansMetadata}
     */
    @jakarta.annotation.Nullable
    public PostPlansMetadata getMetadata() {
        return this.metadata;
    }
    /**
     * Gets the planId property value. The ID of the plan to subscribe to.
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
        writer.writeStringValue("grantee", this.getGrantee());
        writer.writeObjectValue("metadata", this.getMetadata());
        writer.writeStringValue("planId", this.getPlanId());
    }
    /**
     * Sets the grantee property value. A grantee is any entity that receives access to features or entitlements through a Subscription. These can represent users, teams, projects, boards, workspaces, or any other entity in your application that needs feature access.
     * @param value Value to set for the grantee property.
     */
    public void setGrantee(@jakarta.annotation.Nullable final String value) {
        this.grantee = value;
    }
    /**
     * Sets the metadata property value. Per-line-item quantity overrides, keyed by line item slug. Only applicable to non-metered line items with a maxQuantity more than 1.
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final PostPlansMetadata value) {
        this.metadata = value;
    }
    /**
     * Sets the planId property value. The ID of the plan to subscribe to.
     * @param value Value to set for the planId property.
     */
    public void setPlanId(@jakarta.annotation.Nullable final String value) {
        this.planId = value;
    }
}
