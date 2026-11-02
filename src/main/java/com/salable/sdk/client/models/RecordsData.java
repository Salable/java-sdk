package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class RecordsData implements Parsable {
    /**
     * The count property
     */
    private Integer count;
    /**
     * The createdAt property
     */
    private String createdAt;
    /**
     * The id property
     */
    private String id;
    /**
     * The organisation property
     */
    private String organisation;
    /**
     * The ownerId property
     */
    private String ownerId;
    /**
     * The recordedAt property
     */
    private RecordsDataRecordedAt recordedAt;
    /**
     * The status property
     */
    private UntypedNode status;
    /**
     * The updatedAt property
     */
    private String updatedAt;
    /**
     * The usageId property
     */
    private String usageId;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link RecordsData}
     */
    @jakarta.annotation.Nonnull
    public static RecordsData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new RecordsData();
    }
    /**
     * Gets the count property value. The count property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getCount() {
        return this.count;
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
        deserializerMap.put("count", (n) -> { this.setCount(n.getIntegerValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("organisation", (n) -> { this.setOrganisation(n.getStringValue()); });
        deserializerMap.put("ownerId", (n) -> { this.setOwnerId(n.getStringValue()); });
        deserializerMap.put("recordedAt", (n) -> { this.setRecordedAt(n.getObjectValue(RecordsDataRecordedAt::createFromDiscriminatorValue)); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getStringValue()); });
        deserializerMap.put("usageId", (n) -> { this.setUsageId(n.getStringValue()); });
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
     * Gets the recordedAt property value. The recordedAt property
     * @return a {@link RecordsDataRecordedAt}
     */
    @jakarta.annotation.Nullable
    public RecordsDataRecordedAt getRecordedAt() {
        return this.recordedAt;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getStatus() {
        return this.status;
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
     * Gets the usageId property value. The usageId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUsageId() {
        return this.usageId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("count", this.getCount());
        writer.writeStringValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("organisation", this.getOrganisation());
        writer.writeStringValue("ownerId", this.getOwnerId());
        writer.writeObjectValue("recordedAt", this.getRecordedAt());
        writer.writeObjectValue("status", this.getStatus());
        writer.writeStringValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("usageId", this.getUsageId());
    }
    /**
     * Sets the count property value. The count property
     * @param value Value to set for the count property.
     */
    public void setCount(@jakarta.annotation.Nullable final Integer value) {
        this.count = value;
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
     * Sets the recordedAt property value. The recordedAt property
     * @param value Value to set for the recordedAt property.
     */
    public void setRecordedAt(@jakarta.annotation.Nullable final RecordsDataRecordedAt value) {
        this.recordedAt = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final UntypedNode value) {
        this.status = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final String value) {
        this.updatedAt = value;
    }
    /**
     * Sets the usageId property value. The usageId property
     * @param value Value to set for the usageId property.
     */
    public void setUsageId(@jakarta.annotation.Nullable final String value) {
        this.usageId = value;
    }
    /**
     * Composed type wrapper for classes {@link RecordsDataRecordedAtMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class RecordsDataRecordedAt implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link RecordsDataRecordedAtMember1}
         */
        private RecordsDataRecordedAtMember1 recordsDataRecordedAtMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link RecordsDataRecordedAt}
         */
        @jakarta.annotation.Nonnull
        public static RecordsDataRecordedAt createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final RecordsDataRecordedAt result = new RecordsDataRecordedAt();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setRecordsDataRecordedAtMember1(new RecordsDataRecordedAtMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getRecordsDataRecordedAtMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getRecordsDataRecordedAtMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the RecordsData_recordedAtMember1 property value. Composed type representation for type {@link RecordsDataRecordedAtMember1}
         * @return a {@link RecordsDataRecordedAtMember1}
         */
        @jakarta.annotation.Nullable
        public RecordsDataRecordedAtMember1 getRecordsDataRecordedAtMember1() {
            return this.recordsDataRecordedAtMember1;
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
                writer.writeObjectValue(null, this.getRecordsDataRecordedAtMember1());
            }
        }
        /**
         * Sets the RecordsData_recordedAtMember1 property value. Composed type representation for type {@link RecordsDataRecordedAtMember1}
         * @param value Value to set for the RecordsData_recordedAtMember1 property.
         */
        public void setRecordsDataRecordedAtMember1(@jakarta.annotation.Nullable final RecordsDataRecordedAtMember1 value) {
            this.recordsDataRecordedAtMember1 = value;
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
