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
public class ApiSubscriptionPlansIdGetDataPlan implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The archivedAt property
     */
    private ApiSubscriptionPlansIdGetDataPlanArchivedAt archivedAt;
    /**
     * The createdAt property
     */
    private String createdAt;
    /**
     * The entitlements property
     */
    private GetSubscriptionPlanDetailSchemaDataPlanEntitleme entitlements;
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
     * The tierTagId property
     */
    private ApiSubscriptionPlansIdGetDataPlanTierTagId tierTagId;
    /**
     * The trialPeriodDays property
     */
    private ApiSubscriptionPlansIdGetDataPlanTrialPeriodDays trialPeriodDays;
    /**
     * The updatedAt property
     */
    private String updatedAt;
    /**
     * Instantiates a new {@link ApiSubscriptionPlansIdGetDataPlan} and sets the default values.
     */
    public ApiSubscriptionPlansIdGetDataPlan() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ApiSubscriptionPlansIdGetDataPlan}
     */
    @jakarta.annotation.Nonnull
    public static ApiSubscriptionPlansIdGetDataPlan createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ApiSubscriptionPlansIdGetDataPlan();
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
     * @return a {@link ApiSubscriptionPlansIdGetDataPlanArchivedAt}
     */
    @jakarta.annotation.Nullable
    public ApiSubscriptionPlansIdGetDataPlanArchivedAt getArchivedAt() {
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
     * Gets the entitlements property value. The entitlements property
     * @return a {@link GetSubscriptionPlanDetailSchemaDataPlanEntitleme}
     */
    @jakarta.annotation.Nullable
    public GetSubscriptionPlanDetailSchemaDataPlanEntitleme getEntitlements() {
        return this.entitlements;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(12);
        deserializerMap.put("archivedAt", (n) -> { this.setArchivedAt(n.getObjectValue(ApiSubscriptionPlansIdGetDataPlanArchivedAt::createFromDiscriminatorValue)); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getStringValue()); });
        deserializerMap.put("entitlements", (n) -> { this.setEntitlements(n.getObjectValue(GetSubscriptionPlanDetailSchemaDataPlanEntitleme::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("isActive", (n) -> { this.setIsActive(n.getBooleanValue()); });
        deserializerMap.put("isPerpetual", (n) -> { this.setIsPerpetual(n.getBooleanValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("organisation", (n) -> { this.setOrganisation(n.getStringValue()); });
        deserializerMap.put("productId", (n) -> { this.setProductId(n.getStringValue()); });
        deserializerMap.put("tierTagId", (n) -> { this.setTierTagId(n.getObjectValue(ApiSubscriptionPlansIdGetDataPlanTierTagId::createFromDiscriminatorValue)); });
        deserializerMap.put("trialPeriodDays", (n) -> { this.setTrialPeriodDays(n.getObjectValue(ApiSubscriptionPlansIdGetDataPlanTrialPeriodDays::createFromDiscriminatorValue)); });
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
     * Gets the tierTagId property value. The tierTagId property
     * @return a {@link ApiSubscriptionPlansIdGetDataPlanTierTagId}
     */
    @jakarta.annotation.Nullable
    public ApiSubscriptionPlansIdGetDataPlanTierTagId getTierTagId() {
        return this.tierTagId;
    }
    /**
     * Gets the trialPeriodDays property value. The trialPeriodDays property
     * @return a {@link ApiSubscriptionPlansIdGetDataPlanTrialPeriodDays}
     */
    @jakarta.annotation.Nullable
    public ApiSubscriptionPlansIdGetDataPlanTrialPeriodDays getTrialPeriodDays() {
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
        writer.writeObjectValue("entitlements", this.getEntitlements());
        writer.writeStringValue("id", this.getId());
        writer.writeBooleanValue("isActive", this.getIsActive());
        writer.writeBooleanValue("isPerpetual", this.getIsPerpetual());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("organisation", this.getOrganisation());
        writer.writeStringValue("productId", this.getProductId());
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
    public void setArchivedAt(@jakarta.annotation.Nullable final ApiSubscriptionPlansIdGetDataPlanArchivedAt value) {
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
     * Sets the entitlements property value. The entitlements property
     * @param value Value to set for the entitlements property.
     */
    public void setEntitlements(@jakarta.annotation.Nullable final GetSubscriptionPlanDetailSchemaDataPlanEntitleme value) {
        this.entitlements = value;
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
     * Sets the tierTagId property value. The tierTagId property
     * @param value Value to set for the tierTagId property.
     */
    public void setTierTagId(@jakarta.annotation.Nullable final ApiSubscriptionPlansIdGetDataPlanTierTagId value) {
        this.tierTagId = value;
    }
    /**
     * Sets the trialPeriodDays property value. The trialPeriodDays property
     * @param value Value to set for the trialPeriodDays property.
     */
    public void setTrialPeriodDays(@jakarta.annotation.Nullable final ApiSubscriptionPlansIdGetDataPlanTrialPeriodDays value) {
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
     * Composed type wrapper for classes {@link ApiSubscriptionPlansIdGetDataPlanArchivedAtMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ApiSubscriptionPlansIdGetDataPlanArchivedAt implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ApiSubscriptionPlansIdGetDataPlanArchivedAtMember1}
         */
        private ApiSubscriptionPlansIdGetDataPlanArchivedAtMember1 apiSubscriptionPlansIdGetDataPlanArchivedAtMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ApiSubscriptionPlansIdGetDataPlanArchivedAt}
         */
        @jakarta.annotation.Nonnull
        public static ApiSubscriptionPlansIdGetDataPlanArchivedAt createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ApiSubscriptionPlansIdGetDataPlanArchivedAt result = new ApiSubscriptionPlansIdGetDataPlanArchivedAt();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setApiSubscriptionPlansIdGetDataPlanArchivedAtMember1(new ApiSubscriptionPlansIdGetDataPlanArchivedAtMember1());
            }
            return result;
        }
        /**
         * Gets the ApiSubscriptionPlansIdGetDataPlan_archivedAtMember1 property value. Composed type representation for type {@link ApiSubscriptionPlansIdGetDataPlanArchivedAtMember1}
         * @return a {@link ApiSubscriptionPlansIdGetDataPlanArchivedAtMember1}
         */
        @jakarta.annotation.Nullable
        public ApiSubscriptionPlansIdGetDataPlanArchivedAtMember1 getApiSubscriptionPlansIdGetDataPlanArchivedAtMember1() {
            return this.apiSubscriptionPlansIdGetDataPlanArchivedAtMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getApiSubscriptionPlansIdGetDataPlanArchivedAtMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getApiSubscriptionPlansIdGetDataPlanArchivedAtMember1());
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getApiSubscriptionPlansIdGetDataPlanArchivedAtMember1());
            }
        }
        /**
         * Sets the ApiSubscriptionPlansIdGetDataPlan_archivedAtMember1 property value. Composed type representation for type {@link ApiSubscriptionPlansIdGetDataPlanArchivedAtMember1}
         * @param value Value to set for the ApiSubscriptionPlansIdGetDataPlan_archivedAtMember1 property.
         */
        public void setApiSubscriptionPlansIdGetDataPlanArchivedAtMember1(@jakarta.annotation.Nullable final ApiSubscriptionPlansIdGetDataPlanArchivedAtMember1 value) {
            this.apiSubscriptionPlansIdGetDataPlanArchivedAtMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link ApiSubscriptionPlansIdGetDataPlanTierTagIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ApiSubscriptionPlansIdGetDataPlanTierTagId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ApiSubscriptionPlansIdGetDataPlanTierTagIdMember1}
         */
        private ApiSubscriptionPlansIdGetDataPlanTierTagIdMember1 apiSubscriptionPlansIdGetDataPlanTierTagIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ApiSubscriptionPlansIdGetDataPlanTierTagId}
         */
        @jakarta.annotation.Nonnull
        public static ApiSubscriptionPlansIdGetDataPlanTierTagId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ApiSubscriptionPlansIdGetDataPlanTierTagId result = new ApiSubscriptionPlansIdGetDataPlanTierTagId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setApiSubscriptionPlansIdGetDataPlanTierTagIdMember1(new ApiSubscriptionPlansIdGetDataPlanTierTagIdMember1());
            }
            return result;
        }
        /**
         * Gets the ApiSubscriptionPlansIdGetDataPlan_tierTagIdMember1 property value. Composed type representation for type {@link ApiSubscriptionPlansIdGetDataPlanTierTagIdMember1}
         * @return a {@link ApiSubscriptionPlansIdGetDataPlanTierTagIdMember1}
         */
        @jakarta.annotation.Nullable
        public ApiSubscriptionPlansIdGetDataPlanTierTagIdMember1 getApiSubscriptionPlansIdGetDataPlanTierTagIdMember1() {
            return this.apiSubscriptionPlansIdGetDataPlanTierTagIdMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getApiSubscriptionPlansIdGetDataPlanTierTagIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getApiSubscriptionPlansIdGetDataPlanTierTagIdMember1());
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getApiSubscriptionPlansIdGetDataPlanTierTagIdMember1());
            }
        }
        /**
         * Sets the ApiSubscriptionPlansIdGetDataPlan_tierTagIdMember1 property value. Composed type representation for type {@link ApiSubscriptionPlansIdGetDataPlanTierTagIdMember1}
         * @param value Value to set for the ApiSubscriptionPlansIdGetDataPlan_tierTagIdMember1 property.
         */
        public void setApiSubscriptionPlansIdGetDataPlanTierTagIdMember1(@jakarta.annotation.Nullable final ApiSubscriptionPlansIdGetDataPlanTierTagIdMember1 value) {
            this.apiSubscriptionPlansIdGetDataPlanTierTagIdMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link ApiSubscriptionPlansIdGetDataPlanTrialPeriodDaysMember1}, {@link Integer}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ApiSubscriptionPlansIdGetDataPlanTrialPeriodDays implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ApiSubscriptionPlansIdGetDataPlanTrialPeriodDaysMember1}
         */
        private ApiSubscriptionPlansIdGetDataPlanTrialPeriodDaysMember1 apiSubscriptionPlansIdGetDataPlanTrialPeriodDaysMember1;
        /**
         * Composed type representation for type {@link Integer}
         */
        private Integer integer;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ApiSubscriptionPlansIdGetDataPlanTrialPeriodDays}
         */
        @jakarta.annotation.Nonnull
        public static ApiSubscriptionPlansIdGetDataPlanTrialPeriodDays createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ApiSubscriptionPlansIdGetDataPlanTrialPeriodDays result = new ApiSubscriptionPlansIdGetDataPlanTrialPeriodDays();
            if (parseNode.getIntegerValue() != null) {
                result.setInteger(parseNode.getIntegerValue());
            } else {
                result.setApiSubscriptionPlansIdGetDataPlanTrialPeriodDaysMember1(new ApiSubscriptionPlansIdGetDataPlanTrialPeriodDaysMember1());
            }
            return result;
        }
        /**
         * Gets the ApiSubscriptionPlansIdGetDataPlan_trialPeriodDaysMember1 property value. Composed type representation for type {@link ApiSubscriptionPlansIdGetDataPlanTrialPeriodDaysMember1}
         * @return a {@link ApiSubscriptionPlansIdGetDataPlanTrialPeriodDaysMember1}
         */
        @jakarta.annotation.Nullable
        public ApiSubscriptionPlansIdGetDataPlanTrialPeriodDaysMember1 getApiSubscriptionPlansIdGetDataPlanTrialPeriodDaysMember1() {
            return this.apiSubscriptionPlansIdGetDataPlanTrialPeriodDaysMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getApiSubscriptionPlansIdGetDataPlanTrialPeriodDaysMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getApiSubscriptionPlansIdGetDataPlanTrialPeriodDaysMember1());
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
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getInteger() != null) {
                writer.writeIntegerValue(null, this.getInteger());
            } else {
                writer.writeObjectValue(null, this.getApiSubscriptionPlansIdGetDataPlanTrialPeriodDaysMember1());
            }
        }
        /**
         * Sets the ApiSubscriptionPlansIdGetDataPlan_trialPeriodDaysMember1 property value. Composed type representation for type {@link ApiSubscriptionPlansIdGetDataPlanTrialPeriodDaysMember1}
         * @param value Value to set for the ApiSubscriptionPlansIdGetDataPlan_trialPeriodDaysMember1 property.
         */
        public void setApiSubscriptionPlansIdGetDataPlanTrialPeriodDaysMember1(@jakarta.annotation.Nullable final ApiSubscriptionPlansIdGetDataPlanTrialPeriodDaysMember1 value) {
            this.apiSubscriptionPlansIdGetDataPlanTrialPeriodDaysMember1 = value;
        }
        /**
         * Sets the integer property value. Composed type representation for type {@link Integer}
         * @param value Value to set for the integer property.
         */
        public void setInteger(@jakarta.annotation.Nullable final Integer value) {
            this.integer = value;
        }
    }
}
