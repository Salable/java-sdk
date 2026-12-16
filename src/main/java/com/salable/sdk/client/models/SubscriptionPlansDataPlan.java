package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SubscriptionPlansDataPlan implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The archivedAt property
     */
    private SubscriptionPlansDataPlanArchivedAt archivedAt;
    /**
     * The createdAt property
     */
    private String createdAt;
    /**
     * The id property
     */
    private String id;
    /**
     * The isActive property
     */
    private Boolean isActive;
    /**
     * The isPerpetual property
     */
    private Boolean isPerpetual;
    /**
     * The name property
     */
    private String name;
    /**
     * The organisation property
     */
    private String organisation;
    /**
     * The productId property
     */
    private String productId;
    /**
     * The tierTag property
     */
    private DataPlanTierTag tierTag;
    /**
     * The tierTagId property
     */
    private SubscriptionPlansDataPlanTierTagId tierTagId;
    /**
     * The trialPeriodDays property
     */
    private SubscriptionPlansDataPlanTrialPeriodDays trialPeriodDays;
    /**
     * The updatedAt property
     */
    private String updatedAt;
    /**
     * Instantiates a new {@link SubscriptionPlansDataPlan} and sets the default values.
     */
    public SubscriptionPlansDataPlan() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SubscriptionPlansDataPlan}
     */
    @jakarta.annotation.Nonnull
    public static SubscriptionPlansDataPlan createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SubscriptionPlansDataPlan();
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
     * Gets the archivedAt property value. The archivedAt property
     * @return a {@link SubscriptionPlansDataPlanArchivedAt}
     */
    @jakarta.annotation.Nullable
    public SubscriptionPlansDataPlanArchivedAt getArchivedAt() {
        return this.archivedAt;
    }
    /**
     * Gets the createdAt property value. The createdAt property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCreatedAt() {
        return this.createdAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(12);
        deserializerMap.put("archivedAt", (n) -> { this.setArchivedAt(n.getObjectValue(SubscriptionPlansDataPlanArchivedAt::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("isActive", (n) -> { this.setIsActive(n.getBooleanValue()); });
        deserializerMap.put("isPerpetual", (n) -> { this.setIsPerpetual(n.getBooleanValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("organisation", (n) -> { this.setOrganisation(n.getStringValue()); });
        deserializerMap.put("productId", (n) -> { this.setProductId(n.getStringValue()); });
        deserializerMap.put("tierTag", (n) -> { this.setTierTag(n.getObjectValue(DataPlanTierTag::createFromDiscriminatorValue)); });
        deserializerMap.put("tierTagId", (n) -> { this.setTierTagId(n.getObjectValue(SubscriptionPlansDataPlanTierTagId::createFromDiscriminatorValue)); });
        deserializerMap.put("trialPeriodDays", (n) -> { this.setTrialPeriodDays(n.getObjectValue(SubscriptionPlansDataPlanTrialPeriodDays::createFromDiscriminatorValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getStringValue()); });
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
     * Gets the isActive property value. The isActive property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsActive() {
        return this.isActive;
    }
    /**
     * Gets the isPerpetual property value. The isPerpetual property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIsPerpetual() {
        return this.isPerpetual;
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
     * Gets the organisation property value. The organisation property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOrganisation() {
        return this.organisation;
    }
    /**
     * Gets the productId property value. The productId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProductId() {
        return this.productId;
    }
    /**
     * Gets the tierTag property value. The tierTag property
     * @return a {@link DataPlanTierTag}
     */
    @jakarta.annotation.Nullable
    public DataPlanTierTag getTierTag() {
        return this.tierTag;
    }
    /**
     * Gets the tierTagId property value. The tierTagId property
     * @return a {@link SubscriptionPlansDataPlanTierTagId}
     */
    @jakarta.annotation.Nullable
    public SubscriptionPlansDataPlanTierTagId getTierTagId() {
        return this.tierTagId;
    }
    /**
     * Gets the trialPeriodDays property value. The trialPeriodDays property
     * @return a {@link SubscriptionPlansDataPlanTrialPeriodDays}
     */
    @jakarta.annotation.Nullable
    public SubscriptionPlansDataPlanTrialPeriodDays getTrialPeriodDays() {
        return this.trialPeriodDays;
    }
    /**
     * Gets the updatedAt property value. The updatedAt property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUpdatedAt() {
        return this.updatedAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("archivedAt", this.getArchivedAt());
        writer.writeStringValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("id", this.getId());
        writer.writeBooleanValue("isActive", this.getIsActive());
        writer.writeBooleanValue("isPerpetual", this.getIsPerpetual());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("organisation", this.getOrganisation());
        writer.writeStringValue("productId", this.getProductId());
        writer.writeObjectValue("tierTag", this.getTierTag());
        writer.writeObjectValue("tierTagId", this.getTierTagId());
        writer.writeObjectValue("trialPeriodDays", this.getTrialPeriodDays());
        writer.writeStringValue("updatedAt", this.getUpdatedAt());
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
     * Sets the archivedAt property value. The archivedAt property
     * @param value Value to set for the archivedAt property.
     */
    public void setArchivedAt(@jakarta.annotation.Nullable final SubscriptionPlansDataPlanArchivedAt value) {
        this.archivedAt = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final String value) {
        this.createdAt = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the isActive property value. The isActive property
     * @param value Value to set for the isActive property.
     */
    public void setIsActive(@jakarta.annotation.Nullable final Boolean value) {
        this.isActive = value;
    }
    /**
     * Sets the isPerpetual property value. The isPerpetual property
     * @param value Value to set for the isPerpetual property.
     */
    public void setIsPerpetual(@jakarta.annotation.Nullable final Boolean value) {
        this.isPerpetual = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the organisation property value. The organisation property
     * @param value Value to set for the organisation property.
     */
    public void setOrganisation(@jakarta.annotation.Nullable final String value) {
        this.organisation = value;
    }
    /**
     * Sets the productId property value. The productId property
     * @param value Value to set for the productId property.
     */
    public void setProductId(@jakarta.annotation.Nullable final String value) {
        this.productId = value;
    }
    /**
     * Sets the tierTag property value. The tierTag property
     * @param value Value to set for the tierTag property.
     */
    public void setTierTag(@jakarta.annotation.Nullable final DataPlanTierTag value) {
        this.tierTag = value;
    }
    /**
     * Sets the tierTagId property value. The tierTagId property
     * @param value Value to set for the tierTagId property.
     */
    public void setTierTagId(@jakarta.annotation.Nullable final SubscriptionPlansDataPlanTierTagId value) {
        this.tierTagId = value;
    }
    /**
     * Sets the trialPeriodDays property value. The trialPeriodDays property
     * @param value Value to set for the trialPeriodDays property.
     */
    public void setTrialPeriodDays(@jakarta.annotation.Nullable final SubscriptionPlansDataPlanTrialPeriodDays value) {
        this.trialPeriodDays = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final String value) {
        this.updatedAt = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link SubscriptionPlansDataPlanArchivedAtMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class SubscriptionPlansDataPlanArchivedAt implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link SubscriptionPlansDataPlanArchivedAtMember1}
         */
        private SubscriptionPlansDataPlanArchivedAtMember1 subscriptionPlansDataPlanArchivedAtMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link SubscriptionPlansDataPlanArchivedAt}
         */
        @jakarta.annotation.Nonnull
        public static SubscriptionPlansDataPlanArchivedAt createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final SubscriptionPlansDataPlanArchivedAt result = new SubscriptionPlansDataPlanArchivedAt();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setSubscriptionPlansDataPlanArchivedAtMember1(new SubscriptionPlansDataPlanArchivedAtMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getSubscriptionPlansDataPlanArchivedAtMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getSubscriptionPlansDataPlanArchivedAtMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Gets the SubscriptionPlansDataPlan_archivedAtMember1 property value. Composed type representation for type {@link SubscriptionPlansDataPlanArchivedAtMember1}
         * @return a {@link SubscriptionPlansDataPlanArchivedAtMember1}
         */
        @jakarta.annotation.Nullable
        public SubscriptionPlansDataPlanArchivedAtMember1 getSubscriptionPlansDataPlanArchivedAtMember1() {
            return this.subscriptionPlansDataPlanArchivedAtMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getSubscriptionPlansDataPlanArchivedAtMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the SubscriptionPlansDataPlan_archivedAtMember1 property value. Composed type representation for type {@link SubscriptionPlansDataPlanArchivedAtMember1}
         * @param value Value to set for the SubscriptionPlansDataPlan_archivedAtMember1 property.
         */
        public void setSubscriptionPlansDataPlanArchivedAtMember1(@jakarta.annotation.Nullable final SubscriptionPlansDataPlanArchivedAtMember1 value) {
            this.subscriptionPlansDataPlanArchivedAtMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link SubscriptionPlansDataPlanTierTagIdMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class SubscriptionPlansDataPlanTierTagId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link SubscriptionPlansDataPlanTierTagIdMember1}
         */
        private SubscriptionPlansDataPlanTierTagIdMember1 subscriptionPlansDataPlanTierTagIdMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link SubscriptionPlansDataPlanTierTagId}
         */
        @jakarta.annotation.Nonnull
        public static SubscriptionPlansDataPlanTierTagId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final SubscriptionPlansDataPlanTierTagId result = new SubscriptionPlansDataPlanTierTagId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setSubscriptionPlansDataPlanTierTagIdMember1(new SubscriptionPlansDataPlanTierTagIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getSubscriptionPlansDataPlanTierTagIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getSubscriptionPlansDataPlanTierTagIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Gets the SubscriptionPlansDataPlan_tierTagIdMember1 property value. Composed type representation for type {@link SubscriptionPlansDataPlanTierTagIdMember1}
         * @return a {@link SubscriptionPlansDataPlanTierTagIdMember1}
         */
        @jakarta.annotation.Nullable
        public SubscriptionPlansDataPlanTierTagIdMember1 getSubscriptionPlansDataPlanTierTagIdMember1() {
            return this.subscriptionPlansDataPlanTierTagIdMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getSubscriptionPlansDataPlanTierTagIdMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the SubscriptionPlansDataPlan_tierTagIdMember1 property value. Composed type representation for type {@link SubscriptionPlansDataPlanTierTagIdMember1}
         * @param value Value to set for the SubscriptionPlansDataPlan_tierTagIdMember1 property.
         */
        public void setSubscriptionPlansDataPlanTierTagIdMember1(@jakarta.annotation.Nullable final SubscriptionPlansDataPlanTierTagIdMember1 value) {
            this.subscriptionPlansDataPlanTierTagIdMember1 = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link Integer}, {@link SubscriptionPlansDataPlanTrialPeriodDaysMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class SubscriptionPlansDataPlanTrialPeriodDays implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Integer}
         */
        private Integer integer;
        /**
         * Composed type representation for type {@link SubscriptionPlansDataPlanTrialPeriodDaysMember1}
         */
        private SubscriptionPlansDataPlanTrialPeriodDaysMember1 subscriptionPlansDataPlanTrialPeriodDaysMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link SubscriptionPlansDataPlanTrialPeriodDays}
         */
        @jakarta.annotation.Nonnull
        public static SubscriptionPlansDataPlanTrialPeriodDays createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final SubscriptionPlansDataPlanTrialPeriodDays result = new SubscriptionPlansDataPlanTrialPeriodDays();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setSubscriptionPlansDataPlanTrialPeriodDaysMember1(new SubscriptionPlansDataPlanTrialPeriodDaysMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getSubscriptionPlansDataPlanTrialPeriodDaysMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getSubscriptionPlansDataPlanTrialPeriodDaysMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the integer property value. Composed type representation for type {@link Integer}
         * @return a {@link Integer}
         */
        @jakarta.annotation.Nullable
        public Integer getInteger() {
            return this.integer;
        }
        /**
         * Gets the SubscriptionPlansDataPlan_trialPeriodDaysMember1 property value. Composed type representation for type {@link SubscriptionPlansDataPlanTrialPeriodDaysMember1}
         * @return a {@link SubscriptionPlansDataPlanTrialPeriodDaysMember1}
         */
        @jakarta.annotation.Nullable
        public SubscriptionPlansDataPlanTrialPeriodDaysMember1 getSubscriptionPlansDataPlanTrialPeriodDaysMember1() {
            return this.subscriptionPlansDataPlanTrialPeriodDaysMember1;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getInteger() != null) {
                writer.writeIntegerValue(null, this.getInteger());
            } else {
                writer.writeObjectValue(null, this.getSubscriptionPlansDataPlanTrialPeriodDaysMember1());
            }
        }
        /**
         * Sets the integer property value. Composed type representation for type {@link Integer}
         * @param value Value to set for the integer property.
         */
        public void setInteger(@jakarta.annotation.Nullable final Integer value) {
            this.integer = value;
        }
        /**
         * Sets the SubscriptionPlansDataPlan_trialPeriodDaysMember1 property value. Composed type representation for type {@link SubscriptionPlansDataPlanTrialPeriodDaysMember1}
         * @param value Value to set for the SubscriptionPlansDataPlan_trialPeriodDaysMember1 property.
         */
        public void setSubscriptionPlansDataPlanTrialPeriodDaysMember1(@jakarta.annotation.Nullable final SubscriptionPlansDataPlanTrialPeriodDaysMember1 value) {
            this.subscriptionPlansDataPlanTrialPeriodDaysMember1 = value;
        }
    }
}
