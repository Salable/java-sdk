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
public class DataUsage implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private String createdAt;
    /**
     * The id property
     */
    private String id;
    /**
     * The inactiveAt property
     */
    private DataUsageInactiveAt inactiveAt;
    /**
     * The meterSlug property
     */
    private String meterSlug;
    /**
     * The organisation property
     */
    private String organisation;
    /**
     * The ownerId property
     */
    private String ownerId;
    /**
     * The records property
     */
    private ApiSubscriptionPlansIdGetDataSubscriptionPlanLin records;
    /**
     * The stripeSubscriptionItemId property
     */
    private DataUsageStripeSubscriptionItemId stripeSubscriptionItemId;
    /**
     * The updatedAt property
     */
    private String updatedAt;
    /**
     * Instantiates a new {@link DataUsage} and sets the default values.
     */
    public DataUsage() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DataUsage}
     */
    @jakarta.annotation.Nonnull
    public static DataUsage createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DataUsage();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("inactiveAt", (n) -> { this.setInactiveAt(n.getObjectValue(DataUsageInactiveAt::createFromDiscriminatorValue)); });
        deserializerMap.put("meterSlug", (n) -> { this.setMeterSlug(n.getStringValue()); });
        deserializerMap.put("organisation", (n) -> { this.setOrganisation(n.getStringValue()); });
        deserializerMap.put("ownerId", (n) -> { this.setOwnerId(n.getStringValue()); });
        deserializerMap.put("records", (n) -> { this.setRecords(n.getObjectValue(ApiSubscriptionPlansIdGetDataSubscriptionPlanLin::createFromDiscriminatorValue)); });
        deserializerMap.put("stripeSubscriptionItemId", (n) -> { this.setStripeSubscriptionItemId(n.getObjectValue(DataUsageStripeSubscriptionItemId::createFromDiscriminatorValue)); });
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
     * Gets the inactiveAt property value. The inactiveAt property
     * @return a {@link DataUsageInactiveAt}
     */
    @jakarta.annotation.Nullable
    public DataUsageInactiveAt getInactiveAt() {
        return this.inactiveAt;
    }
    /**
     * Gets the meterSlug property value. The meterSlug property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMeterSlug() {
        return this.meterSlug;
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
     * Gets the ownerId property value. The ownerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOwnerId() {
        return this.ownerId;
    }
    /**
     * Gets the records property value. The records property
     * @return a {@link ApiSubscriptionPlansIdGetDataSubscriptionPlanLin}
     */
    @jakarta.annotation.Nullable
    public ApiSubscriptionPlansIdGetDataSubscriptionPlanLin getRecords() {
        return this.records;
    }
    /**
     * Gets the stripeSubscriptionItemId property value. The stripeSubscriptionItemId property
     * @return a {@link DataUsageStripeSubscriptionItemId}
     */
    @jakarta.annotation.Nullable
    public DataUsageStripeSubscriptionItemId getStripeSubscriptionItemId() {
        return this.stripeSubscriptionItemId;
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
        writer.writeStringValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("inactiveAt", this.getInactiveAt());
        writer.writeStringValue("meterSlug", this.getMeterSlug());
        writer.writeStringValue("organisation", this.getOrganisation());
        writer.writeStringValue("ownerId", this.getOwnerId());
        writer.writeObjectValue("records", this.getRecords());
        writer.writeObjectValue("stripeSubscriptionItemId", this.getStripeSubscriptionItemId());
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
     * Sets the inactiveAt property value. The inactiveAt property
     * @param value Value to set for the inactiveAt property.
     */
    public void setInactiveAt(@jakarta.annotation.Nullable final DataUsageInactiveAt value) {
        this.inactiveAt = value;
    }
    /**
     * Sets the meterSlug property value. The meterSlug property
     * @param value Value to set for the meterSlug property.
     */
    public void setMeterSlug(@jakarta.annotation.Nullable final String value) {
        this.meterSlug = value;
    }
    /**
     * Sets the organisation property value. The organisation property
     * @param value Value to set for the organisation property.
     */
    public void setOrganisation(@jakarta.annotation.Nullable final String value) {
        this.organisation = value;
    }
    /**
     * Sets the ownerId property value. The ownerId property
     * @param value Value to set for the ownerId property.
     */
    public void setOwnerId(@jakarta.annotation.Nullable final String value) {
        this.ownerId = value;
    }
    /**
     * Sets the records property value. The records property
     * @param value Value to set for the records property.
     */
    public void setRecords(@jakarta.annotation.Nullable final ApiSubscriptionPlansIdGetDataSubscriptionPlanLin value) {
        this.records = value;
    }
    /**
     * Sets the stripeSubscriptionItemId property value. The stripeSubscriptionItemId property
     * @param value Value to set for the stripeSubscriptionItemId property.
     */
    public void setStripeSubscriptionItemId(@jakarta.annotation.Nullable final DataUsageStripeSubscriptionItemId value) {
        this.stripeSubscriptionItemId = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final String value) {
        this.updatedAt = value;
    }
    /**
     * Composed type wrapper for classes {@link DataUsageInactiveAtMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DataUsageInactiveAt implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DataUsageInactiveAtMember1}
         */
        private DataUsageInactiveAtMember1 dataUsageInactiveAtMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DataUsageInactiveAt}
         */
        @jakarta.annotation.Nonnull
        public static DataUsageInactiveAt createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DataUsageInactiveAt result = new DataUsageInactiveAt();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setDataUsageInactiveAtMember1(new DataUsageInactiveAtMember1());
            }
            return result;
        }
        /**
         * Gets the DataUsage_inactiveAtMember1 property value. Composed type representation for type {@link DataUsageInactiveAtMember1}
         * @return a {@link DataUsageInactiveAtMember1}
         */
        @jakarta.annotation.Nullable
        public DataUsageInactiveAtMember1 getDataUsageInactiveAtMember1() {
            return this.dataUsageInactiveAtMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDataUsageInactiveAtMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDataUsageInactiveAtMember1());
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
                writer.writeObjectValue(null, this.getDataUsageInactiveAtMember1());
            }
        }
        /**
         * Sets the DataUsage_inactiveAtMember1 property value. Composed type representation for type {@link DataUsageInactiveAtMember1}
         * @param value Value to set for the DataUsage_inactiveAtMember1 property.
         */
        public void setDataUsageInactiveAtMember1(@jakarta.annotation.Nullable final DataUsageInactiveAtMember1 value) {
            this.dataUsageInactiveAtMember1 = value;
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
     * Composed type wrapper for classes {@link DataUsageStripeSubscriptionItemIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class DataUsageStripeSubscriptionItemId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link DataUsageStripeSubscriptionItemIdMember1}
         */
        private DataUsageStripeSubscriptionItemIdMember1 dataUsageStripeSubscriptionItemIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link DataUsageStripeSubscriptionItemId}
         */
        @jakarta.annotation.Nonnull
        public static DataUsageStripeSubscriptionItemId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final DataUsageStripeSubscriptionItemId result = new DataUsageStripeSubscriptionItemId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setDataUsageStripeSubscriptionItemIdMember1(new DataUsageStripeSubscriptionItemIdMember1());
            }
            return result;
        }
        /**
         * Gets the DataUsage_stripeSubscriptionItemIdMember1 property value. Composed type representation for type {@link DataUsageStripeSubscriptionItemIdMember1}
         * @return a {@link DataUsageStripeSubscriptionItemIdMember1}
         */
        @jakarta.annotation.Nullable
        public DataUsageStripeSubscriptionItemIdMember1 getDataUsageStripeSubscriptionItemIdMember1() {
            return this.dataUsageStripeSubscriptionItemIdMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getDataUsageStripeSubscriptionItemIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getDataUsageStripeSubscriptionItemIdMember1());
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
                writer.writeObjectValue(null, this.getDataUsageStripeSubscriptionItemIdMember1());
            }
        }
        /**
         * Sets the DataUsage_stripeSubscriptionItemIdMember1 property value. Composed type representation for type {@link DataUsageStripeSubscriptionItemIdMember1}
         * @param value Value to set for the DataUsage_stripeSubscriptionItemIdMember1 property.
         */
        public void setDataUsageStripeSubscriptionItemIdMember1(@jakarta.annotation.Nullable final DataUsageStripeSubscriptionItemIdMember1 value) {
            this.dataUsageStripeSubscriptionItemIdMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
}
