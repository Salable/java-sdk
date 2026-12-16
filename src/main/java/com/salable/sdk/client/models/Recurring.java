package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class Recurring implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The aggregate_usage property
     */
    private UntypedNode aggregateUsage;
    /**
     * The interval property
     */
    private String interval;
    /**
     * The interval_count property
     */
    private Integer intervalCount;
    /**
     * The meter property
     */
    private UntypedNode meter;
    /**
     * The trial_period_days property
     */
    private UntypedNode trialPeriodDays;
    /**
     * The usage_type property
     */
    private String usageType;
    /**
     * Instantiates a new {@link Recurring} and sets the default values.
     */
    public Recurring() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link Recurring}
     */
    @jakarta.annotation.Nonnull
    public static Recurring createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new Recurring();
    }
    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return a {@link Map<String, Object>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, Object> getAdditionalData() {
        return this.additionalData;
    }
    /**
     * Gets the aggregate_usage property value. The aggregate_usage property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getAggregateUsage() {
        return this.aggregateUsage;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("aggregate_usage", (n) -> { this.setAggregateUsage(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("interval", (n) -> { this.setInterval(n.getStringValue()); });
        deserializerMap.put("interval_count", (n) -> { this.setIntervalCount(n.getIntegerValue()); });
        deserializerMap.put("meter", (n) -> { this.setMeter(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("trial_period_days", (n) -> { this.setTrialPeriodDays(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("usage_type", (n) -> { this.setUsageType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the interval property value. The interval property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInterval() {
        return this.interval;
    }
    /**
     * Gets the interval_count property value. The interval_count property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getIntervalCount() {
        return this.intervalCount;
    }
    /**
     * Gets the meter property value. The meter property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getMeter() {
        return this.meter;
    }
    /**
     * Gets the trial_period_days property value. The trial_period_days property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getTrialPeriodDays() {
        return this.trialPeriodDays;
    }
    /**
     * Gets the usage_type property value. The usage_type property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUsageType() {
        return this.usageType;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("aggregate_usage", this.getAggregateUsage());
        writer.writeStringValue("interval", this.getInterval());
        writer.writeIntegerValue("interval_count", this.getIntervalCount());
        writer.writeObjectValue("meter", this.getMeter());
        writer.writeObjectValue("trial_period_days", this.getTrialPeriodDays());
        writer.writeStringValue("usage_type", this.getUsageType());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the aggregate_usage property value. The aggregate_usage property
     * @param value Value to set for the aggregate_usage property.
     */
    public void setAggregateUsage(@jakarta.annotation.Nullable final UntypedNode value) {
        this.aggregateUsage = value;
    }
    /**
     * Sets the interval property value. The interval property
     * @param value Value to set for the interval property.
     */
    public void setInterval(@jakarta.annotation.Nullable final String value) {
        this.interval = value;
    }
    /**
     * Sets the interval_count property value. The interval_count property
     * @param value Value to set for the interval_count property.
     */
    public void setIntervalCount(@jakarta.annotation.Nullable final Integer value) {
        this.intervalCount = value;
    }
    /**
     * Sets the meter property value. The meter property
     * @param value Value to set for the meter property.
     */
    public void setMeter(@jakarta.annotation.Nullable final UntypedNode value) {
        this.meter = value;
    }
    /**
     * Sets the trial_period_days property value. The trial_period_days property
     * @param value Value to set for the trial_period_days property.
     */
    public void setTrialPeriodDays(@jakarta.annotation.Nullable final UntypedNode value) {
        this.trialPeriodDays = value;
    }
    /**
     * Sets the usage_type property value. The usage_type property
     * @param value Value to set for the usage_type property.
     */
    public void setUsageType(@jakarta.annotation.Nullable final String value) {
        this.usageType = value;
    }
}
