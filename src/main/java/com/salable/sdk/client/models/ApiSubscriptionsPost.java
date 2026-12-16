package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ApiSubscriptionsPost implements Parsable {
    /**
     * When `true`, the subscription will be cancelled at the end of the current billing period rather than renewing. Required and must be `true` when `expiryDate` is provided without an `interval`.
     */
    private Boolean cancelAtPeriodEnd;
    /**
     * A future ISO 8601 date-time with a timezone offset or `Z`. The value is stored and compared in UTC. When `interval` is omitted, `cancelAtPeriodEnd` must be `true`. Cannot be used together with `isPerpetual`.
     */
    private OffsetDateTime expiryDate;
    /**
     * When `true`, tier-tag conflicts between requested plans or an owner&apos;s active subscriptions are ignored.
     */
    private Boolean ignoreTierTagRestrictions;
    /**
     * The billing interval for the subscription. One of `day`, `week`, `month`, `year`.
     */
    private ApiSubscriptionsPostInterval interval;
    /**
     * The number of intervals between each billing cycle. For example, `2` with interval `month` means every 2 months.
     */
    private Double intervalCount;
    /**
     * When `true`, the subscription never expires. Cannot be used together with `expiryDate` or `cancelAtPeriodEnd`.
     */
    private Boolean isPerpetual;
    /**
     * An owner is the tenant a subscription, cart, receipt, or usage record belongs to. Usually a team, organization, or workspace ID, or the user ID for single-user products.
     */
    private String owner;
    /**
     * The plans to include in this subscription. At least one plan is required.
     */
    private java.util.List<PostPlans> plans;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ApiSubscriptionsPost}
     */
    @jakarta.annotation.Nonnull
    public static ApiSubscriptionsPost createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ApiSubscriptionsPost();
    }
    /**
     * Gets the cancelAtPeriodEnd property value. When `true`, the subscription will be cancelled at the end of the current billing period rather than renewing. Required and must be `true` when `expiryDate` is provided without an `interval`.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCancelAtPeriodEnd() {
        return this.cancelAtPeriodEnd;
    }
    /**
     * Gets the expiryDate property value. A future ISO 8601 date-time with a timezone offset or `Z`. The value is stored and compared in UTC. When `interval` is omitted, `cancelAtPeriodEnd` must be `true`. Cannot be used together with `isPerpetual`.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getExpiryDate() {
        return this.expiryDate;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("cancelAtPeriodEnd", (n) -> { this.setCancelAtPeriodEnd(n.getBooleanValue()); });
        deserializerMap.put("expiryDate", (n) -> { this.setExpiryDate(n.getOffsetDateTimeValue()); });
        deserializerMap.put("ignoreTierTagRestrictions", (n) -> { this.setIgnoreTierTagRestrictions(n.getBooleanValue()); });
        deserializerMap.put("interval", (n) -> { this.setInterval(n.getEnumValue(ApiSubscriptionsPostInterval::forValue)); });
        deserializerMap.put("intervalCount", (n) -> { this.setIntervalCount(n.getDoubleValue()); });
        deserializerMap.put("isPerpetual", (n) -> { this.setIsPerpetual(n.getBooleanValue()); });
        deserializerMap.put("owner", (n) -> { this.setOwner(n.getStringValue()); });
        deserializerMap.put("plans", (n) -> { this.setPlans(n.getCollectionOfObjectValues(PostPlans::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the ignoreTierTagRestrictions property value. When `true`, tier-tag conflicts between requested plans or an owner&apos;s active subscriptions are ignored.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIgnoreTierTagRestrictions() {
        return this.ignoreTierTagRestrictions;
    }
    /**
     * Gets the interval property value. The billing interval for the subscription. One of `day`, `week`, `month`, `year`.
     * @return a {@link ApiSubscriptionsPostInterval}
     */
    @jakarta.annotation.Nullable
    public ApiSubscriptionsPostInterval getInterval() {
        return this.interval;
    }
    /**
     * Gets the intervalCount property value. The number of intervals between each billing cycle. For example, `2` with interval `month` means every 2 months.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getIntervalCount() {
        return this.intervalCount;
    }
    /**
     * Gets the isPerpetual property value. When `true`, the subscription never expires. Cannot be used together with `expiryDate` or `cancelAtPeriodEnd`.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsPerpetual() {
        return this.isPerpetual;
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
     * Gets the plans property value. The plans to include in this subscription. At least one plan is required.
     * @return a {@link java.util.List<PostPlans>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PostPlans> getPlans() {
        return this.plans;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("cancelAtPeriodEnd", this.getCancelAtPeriodEnd());
        writer.writeOffsetDateTimeValue("expiryDate", this.getExpiryDate());
        writer.writeBooleanValue("ignoreTierTagRestrictions", this.getIgnoreTierTagRestrictions());
        writer.writeEnumValue("interval", this.getInterval());
        writer.writeDoubleValue("intervalCount", this.getIntervalCount());
        writer.writeBooleanValue("isPerpetual", this.getIsPerpetual());
        writer.writeStringValue("owner", this.getOwner());
        writer.writeCollectionOfObjectValues("plans", this.getPlans());
    }
    /**
     * Sets the cancelAtPeriodEnd property value. When `true`, the subscription will be cancelled at the end of the current billing period rather than renewing. Required and must be `true` when `expiryDate` is provided without an `interval`.
     * @param value Value to set for the cancelAtPeriodEnd property.
     */
    public void setCancelAtPeriodEnd(@jakarta.annotation.Nullable final Boolean value) {
        this.cancelAtPeriodEnd = value;
    }
    /**
     * Sets the expiryDate property value. A future ISO 8601 date-time with a timezone offset or `Z`. The value is stored and compared in UTC. When `interval` is omitted, `cancelAtPeriodEnd` must be `true`. Cannot be used together with `isPerpetual`.
     * @param value Value to set for the expiryDate property.
     */
    public void setExpiryDate(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.expiryDate = value;
    }
    /**
     * Sets the ignoreTierTagRestrictions property value. When `true`, tier-tag conflicts between requested plans or an owner&apos;s active subscriptions are ignored.
     * @param value Value to set for the ignoreTierTagRestrictions property.
     */
    public void setIgnoreTierTagRestrictions(@jakarta.annotation.Nullable final Boolean value) {
        this.ignoreTierTagRestrictions = value;
    }
    /**
     * Sets the interval property value. The billing interval for the subscription. One of `day`, `week`, `month`, `year`.
     * @param value Value to set for the interval property.
     */
    public void setInterval(@jakarta.annotation.Nullable final ApiSubscriptionsPostInterval value) {
        this.interval = value;
    }
    /**
     * Sets the intervalCount property value. The number of intervals between each billing cycle. For example, `2` with interval `month` means every 2 months.
     * @param value Value to set for the intervalCount property.
     */
    public void setIntervalCount(@jakarta.annotation.Nullable final Double value) {
        this.intervalCount = value;
    }
    /**
     * Sets the isPerpetual property value. When `true`, the subscription never expires. Cannot be used together with `expiryDate` or `cancelAtPeriodEnd`.
     * @param value Value to set for the isPerpetual property.
     */
    public void setIsPerpetual(@jakarta.annotation.Nullable final Boolean value) {
        this.isPerpetual = value;
    }
    /**
     * Sets the owner property value. An owner is the tenant a subscription, cart, receipt, or usage record belongs to. Usually a team, organization, or workspace ID, or the user ID for single-user products.
     * @param value Value to set for the owner property.
     */
    public void setOwner(@jakarta.annotation.Nullable final String value) {
        this.owner = value;
    }
    /**
     * Sets the plans property value. The plans to include in this subscription. At least one plan is required.
     * @param value Value to set for the plans property.
     */
    public void setPlans(@jakarta.annotation.Nullable final java.util.List<PostPlans> value) {
        this.plans = value;
    }
}
