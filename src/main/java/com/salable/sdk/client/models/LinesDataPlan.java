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
public class LinesDataPlan implements AdditionalDataHolder, Parsable {
    /**
     * The active property
     */
    private Boolean active;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The aggregate_usage property
     */
    private UntypedNode aggregateUsage;
    /**
     * The amount property
     */
    private Integer amount;
    /**
     * The amount_decimal property
     */
    private String amountDecimal;
    /**
     * The billing_scheme property
     */
    private String billingScheme;
    /**
     * The created property
     */
    private Integer created;
    /**
     * The currency property
     */
    private String currency;
    /**
     * The id property
     */
    private String id;
    /**
     * The interval property
     */
    private String interval;
    /**
     * The interval_count property
     */
    private Integer intervalCount;
    /**
     * The livemode property
     */
    private Boolean livemode;
    /**
     * The metadata property
     */
    private PlanMetadata metadata;
    /**
     * The meter property
     */
    private UntypedNode meter;
    /**
     * The nickname property
     */
    private String nickname;
    /**
     * The object property
     */
    private String objectEscaped;
    /**
     * The product property
     */
    private String product;
    /**
     * The tiers_mode property
     */
    private UntypedNode tiersMode;
    /**
     * The transform_usage property
     */
    private UntypedNode transformUsage;
    /**
     * The trial_period_days property
     */
    private UntypedNode trialPeriodDays;
    /**
     * The usage_type property
     */
    private String usageType;
    /**
     * Instantiates a new {@link LinesDataPlan} and sets the default values.
     */
    public LinesDataPlan() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link LinesDataPlan}
     */
    @jakarta.annotation.Nonnull
    public static LinesDataPlan createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new LinesDataPlan();
    }
    /**
     * Gets the active property value. The active property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getActive() {
        return this.active;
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
     * Gets the amount property value. The amount property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getAmount() {
        return this.amount;
    }
    /**
     * Gets the amount_decimal property value. The amount_decimal property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAmountDecimal() {
        return this.amountDecimal;
    }
    /**
     * Gets the billing_scheme property value. The billing_scheme property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBillingScheme() {
        return this.billingScheme;
    }
    /**
     * Gets the created property value. The created property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getCreated() {
        return this.created;
    }
    /**
     * Gets the currency property value. The currency property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCurrency() {
        return this.currency;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(20);
        deserializerMap.put("active", (n) -> { this.setActive(n.getBooleanValue()); });
        deserializerMap.put("aggregate_usage", (n) -> { this.setAggregateUsage(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("amount", (n) -> { this.setAmount(n.getIntegerValue()); });
        deserializerMap.put("amount_decimal", (n) -> { this.setAmountDecimal(n.getStringValue()); });
        deserializerMap.put("billing_scheme", (n) -> { this.setBillingScheme(n.getStringValue()); });
        deserializerMap.put("created", (n) -> { this.setCreated(n.getIntegerValue()); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("interval", (n) -> { this.setInterval(n.getStringValue()); });
        deserializerMap.put("interval_count", (n) -> { this.setIntervalCount(n.getIntegerValue()); });
        deserializerMap.put("livemode", (n) -> { this.setLivemode(n.getBooleanValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(PlanMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("meter", (n) -> { this.setMeter(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("nickname", (n) -> { this.setNickname(n.getStringValue()); });
        deserializerMap.put("object", (n) -> { this.setObject(n.getStringValue()); });
        deserializerMap.put("product", (n) -> { this.setProduct(n.getStringValue()); });
        deserializerMap.put("tiers_mode", (n) -> { this.setTiersMode(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("transform_usage", (n) -> { this.setTransformUsage(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("trial_period_days", (n) -> { this.setTrialPeriodDays(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("usage_type", (n) -> { this.setUsageType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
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
     * Gets the livemode property value. The livemode property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getLivemode() {
        return this.livemode;
    }
    /**
     * Gets the metadata property value. The metadata property
     * @return a {@link PlanMetadata}
     */
    @jakarta.annotation.Nullable
    public PlanMetadata getMetadata() {
        return this.metadata;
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
     * Gets the nickname property value. The nickname property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNickname() {
        return this.nickname;
    }
    /**
     * Gets the object property value. The object property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getObject() {
        return this.objectEscaped;
    }
    /**
     * Gets the product property value. The product property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProduct() {
        return this.product;
    }
    /**
     * Gets the tiers_mode property value. The tiers_mode property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getTiersMode() {
        return this.tiersMode;
    }
    /**
     * Gets the transform_usage property value. The transform_usage property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getTransformUsage() {
        return this.transformUsage;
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
        writer.writeBooleanValue("active", this.getActive());
        writer.writeObjectValue("aggregate_usage", this.getAggregateUsage());
        writer.writeIntegerValue("amount", this.getAmount());
        writer.writeStringValue("amount_decimal", this.getAmountDecimal());
        writer.writeStringValue("billing_scheme", this.getBillingScheme());
        writer.writeIntegerValue("created", this.getCreated());
        writer.writeStringValue("currency", this.getCurrency());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("interval", this.getInterval());
        writer.writeIntegerValue("interval_count", this.getIntervalCount());
        writer.writeBooleanValue("livemode", this.getLivemode());
        writer.writeObjectValue("metadata", this.getMetadata());
        writer.writeObjectValue("meter", this.getMeter());
        writer.writeStringValue("nickname", this.getNickname());
        writer.writeStringValue("object", this.getObject());
        writer.writeStringValue("product", this.getProduct());
        writer.writeObjectValue("tiers_mode", this.getTiersMode());
        writer.writeObjectValue("transform_usage", this.getTransformUsage());
        writer.writeObjectValue("trial_period_days", this.getTrialPeriodDays());
        writer.writeStringValue("usage_type", this.getUsageType());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the active property value. The active property
     * @param value Value to set for the active property.
     */
    public void setActive(@jakarta.annotation.Nullable final Boolean value) {
        this.active = value;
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
     * Sets the amount property value. The amount property
     * @param value Value to set for the amount property.
     */
    public void setAmount(@jakarta.annotation.Nullable final Integer value) {
        this.amount = value;
    }
    /**
     * Sets the amount_decimal property value. The amount_decimal property
     * @param value Value to set for the amount_decimal property.
     */
    public void setAmountDecimal(@jakarta.annotation.Nullable final String value) {
        this.amountDecimal = value;
    }
    /**
     * Sets the billing_scheme property value. The billing_scheme property
     * @param value Value to set for the billing_scheme property.
     */
    public void setBillingScheme(@jakarta.annotation.Nullable final String value) {
        this.billingScheme = value;
    }
    /**
     * Sets the created property value. The created property
     * @param value Value to set for the created property.
     */
    public void setCreated(@jakarta.annotation.Nullable final Integer value) {
        this.created = value;
    }
    /**
     * Sets the currency property value. The currency property
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final String value) {
        this.currency = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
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
     * Sets the livemode property value. The livemode property
     * @param value Value to set for the livemode property.
     */
    public void setLivemode(@jakarta.annotation.Nullable final Boolean value) {
        this.livemode = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final PlanMetadata value) {
        this.metadata = value;
    }
    /**
     * Sets the meter property value. The meter property
     * @param value Value to set for the meter property.
     */
    public void setMeter(@jakarta.annotation.Nullable final UntypedNode value) {
        this.meter = value;
    }
    /**
     * Sets the nickname property value. The nickname property
     * @param value Value to set for the nickname property.
     */
    public void setNickname(@jakarta.annotation.Nullable final String value) {
        this.nickname = value;
    }
    /**
     * Sets the object property value. The object property
     * @param value Value to set for the object property.
     */
    public void setObject(@jakarta.annotation.Nullable final String value) {
        this.objectEscaped = value;
    }
    /**
     * Sets the product property value. The product property
     * @param value Value to set for the product property.
     */
    public void setProduct(@jakarta.annotation.Nullable final String value) {
        this.product = value;
    }
    /**
     * Sets the tiers_mode property value. The tiers_mode property
     * @param value Value to set for the tiers_mode property.
     */
    public void setTiersMode(@jakarta.annotation.Nullable final UntypedNode value) {
        this.tiersMode = value;
    }
    /**
     * Sets the transform_usage property value. The transform_usage property
     * @param value Value to set for the transform_usage property.
     */
    public void setTransformUsage(@jakarta.annotation.Nullable final UntypedNode value) {
        this.transformUsage = value;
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
