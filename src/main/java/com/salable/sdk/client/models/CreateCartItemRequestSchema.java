package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CreateCartItemRequestSchema implements Parsable {
    /**
     * The ID of the cart to add this item to. The cart&apos;s status must be active.
     */
    private String cartId;
    /**
     * The grantee to assign this cart item to. Pass any identifier like a user ID to assign to an individual grantee. If the value is not provided, the cart `owner` is used. To assign to a group, pass a group ID prefixed with `grp_`, useful for onboarding entire teams (only applicable to per-seat). The grantee will receive access to the plan&apos;s when the subscription is active.
     */
    private String grantee;
    /**
     * The billing interval for this cart item. One of `day`, `week`, `month`, `year`. If the cart already has an interval set, this value must match it.
     */
    private CreateCartItemRequestSchemaInterval interval;
    /**
     * The number of intervals between billing cycles. If the cart already has an interval count set, this value must match it.
     */
    private Double intervalCount;
    /**
     * Optional per-line-item configuration, keyed by line item slug. Use this to set the quantity for per-seat line items. Not applicable to metered line items or per-seat line items with a flat-rate billing scheme.
     */
    private CreateCartItemRequestSchemaMetadata2 metadata;
    /**
     * The ID of the plan to add to the cart. Each plan can only appear once per cart.
     */
    private String planId;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CreateCartItemRequestSchema}
     */
    @jakarta.annotation.Nonnull
    public static CreateCartItemRequestSchema createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CreateCartItemRequestSchema();
    }
    /**
     * Gets the cartId property value. The ID of the cart to add this item to. The cart&apos;s status must be active.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCartId() {
        return this.cartId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("cartId", (n) -> { this.setCartId(n.getStringValue()); });
        deserializerMap.put("grantee", (n) -> { this.setGrantee(n.getStringValue()); });
        deserializerMap.put("interval", (n) -> { this.setInterval(n.getEnumValue(CreateCartItemRequestSchemaInterval::forValue)); });
        deserializerMap.put("intervalCount", (n) -> { this.setIntervalCount(n.getDoubleValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(CreateCartItemRequestSchemaMetadata2::createFromDiscriminatorValue)); });
        deserializerMap.put("planId", (n) -> { this.setPlanId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the grantee property value. The grantee to assign this cart item to. Pass any identifier like a user ID to assign to an individual grantee. If the value is not provided, the cart `owner` is used. To assign to a group, pass a group ID prefixed with `grp_`, useful for onboarding entire teams (only applicable to per-seat). The grantee will receive access to the plan&apos;s when the subscription is active.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getGrantee() {
        return this.grantee;
    }
    /**
     * Gets the interval property value. The billing interval for this cart item. One of `day`, `week`, `month`, `year`. If the cart already has an interval set, this value must match it.
     * @return a {@link CreateCartItemRequestSchemaInterval}
     */
    @jakarta.annotation.Nullable
    public CreateCartItemRequestSchemaInterval getInterval() {
        return this.interval;
    }
    /**
     * Gets the intervalCount property value. The number of intervals between billing cycles. If the cart already has an interval count set, this value must match it.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getIntervalCount() {
        return this.intervalCount;
    }
    /**
     * Gets the metadata property value. Optional per-line-item configuration, keyed by line item slug. Use this to set the quantity for per-seat line items. Not applicable to metered line items or per-seat line items with a flat-rate billing scheme.
     * @return a {@link CreateCartItemRequestSchemaMetadata2}
     */
    @jakarta.annotation.Nullable
    public CreateCartItemRequestSchemaMetadata2 getMetadata() {
        return this.metadata;
    }
    /**
     * Gets the planId property value. The ID of the plan to add to the cart. Each plan can only appear once per cart.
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
        writer.writeStringValue("cartId", this.getCartId());
        writer.writeStringValue("grantee", this.getGrantee());
        writer.writeEnumValue("interval", this.getInterval());
        writer.writeDoubleValue("intervalCount", this.getIntervalCount());
        writer.writeObjectValue("metadata", this.getMetadata());
        writer.writeStringValue("planId", this.getPlanId());
    }
    /**
     * Sets the cartId property value. The ID of the cart to add this item to. The cart&apos;s status must be active.
     * @param value Value to set for the cartId property.
     */
    public void setCartId(@jakarta.annotation.Nullable final String value) {
        this.cartId = value;
    }
    /**
     * Sets the grantee property value. The grantee to assign this cart item to. Pass any identifier like a user ID to assign to an individual grantee. If the value is not provided, the cart `owner` is used. To assign to a group, pass a group ID prefixed with `grp_`, useful for onboarding entire teams (only applicable to per-seat). The grantee will receive access to the plan&apos;s when the subscription is active.
     * @param value Value to set for the grantee property.
     */
    public void setGrantee(@jakarta.annotation.Nullable final String value) {
        this.grantee = value;
    }
    /**
     * Sets the interval property value. The billing interval for this cart item. One of `day`, `week`, `month`, `year`. If the cart already has an interval set, this value must match it.
     * @param value Value to set for the interval property.
     */
    public void setInterval(@jakarta.annotation.Nullable final CreateCartItemRequestSchemaInterval value) {
        this.interval = value;
    }
    /**
     * Sets the intervalCount property value. The number of intervals between billing cycles. If the cart already has an interval count set, this value must match it.
     * @param value Value to set for the intervalCount property.
     */
    public void setIntervalCount(@jakarta.annotation.Nullable final Double value) {
        this.intervalCount = value;
    }
    /**
     * Sets the metadata property value. Optional per-line-item configuration, keyed by line item slug. Use this to set the quantity for per-seat line items. Not applicable to metered line items or per-seat line items with a flat-rate billing scheme.
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final CreateCartItemRequestSchemaMetadata2 value) {
        this.metadata = value;
    }
    /**
     * Sets the planId property value. The ID of the plan to add to the cart. Each plan can only appear once per cart.
     * @param value Value to set for the planId property.
     */
    public void setPlanId(@jakarta.annotation.Nullable final String value) {
        this.planId = value;
    }
}
