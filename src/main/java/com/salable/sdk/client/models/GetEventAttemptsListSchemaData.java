package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.microsoft.kiota.serialization.UntypedNode;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class GetEventAttemptsListSchemaData implements Parsable {
    /**
     * The attempt property
     */
    private Integer attempt;
    /**
     * The createdAt property
     */
    private String createdAt;
    /**
     * The destinationId property
     */
    private String destinationId;
    /**
     * The id property
     */
    private String id;
    /**
     * The message property
     */
    private String message;
    /**
     * The organisation property
     */
    private String organisation;
    /**
     * The responseCode property
     */
    private Integer responseCode;
    /**
     * The responseReceived property
     */
    private Boolean responseReceived;
    /**
     * The scheduledAt property
     */
    private String scheduledAt;
    /**
     * The sentCount property
     */
    private Integer sentCount;
    /**
     * The status property
     */
    private UntypedNode status;
    /**
     * The updatedAt property
     */
    private String updatedAt;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link GetEventAttemptsListSchemaData}
     */
    @jakarta.annotation.Nonnull
    public static GetEventAttemptsListSchemaData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new GetEventAttemptsListSchemaData();
    }
    /**
     * Gets the attempt property value. The attempt property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getAttempt() {
        return this.attempt;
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
     * Gets the destinationId property value. The destinationId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDestinationId() {
        return this.destinationId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(12);
        deserializerMap.put("attempt", (n) -> { this.setAttempt(n.getIntegerValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getStringValue()); });
        deserializerMap.put("destinationId", (n) -> { this.setDestinationId(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("message", (n) -> { this.setMessage(n.getStringValue()); });
        deserializerMap.put("organisation", (n) -> { this.setOrganisation(n.getStringValue()); });
        deserializerMap.put("responseCode", (n) -> { this.setResponseCode(n.getIntegerValue()); });
        deserializerMap.put("responseReceived", (n) -> { this.setResponseReceived(n.getBooleanValue()); });
        deserializerMap.put("scheduledAt", (n) -> { this.setScheduledAt(n.getStringValue()); });
        deserializerMap.put("sentCount", (n) -> { this.setSentCount(n.getIntegerValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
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
     * Gets the message property value. The message property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMessage() {
        return this.message;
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
     * Gets the responseCode property value. The responseCode property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getResponseCode() {
        return this.responseCode;
    }
    /**
     * Gets the responseReceived property value. The responseReceived property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getResponseReceived() {
        return this.responseReceived;
    }
    /**
     * Gets the scheduledAt property value. The scheduledAt property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getScheduledAt() {
        return this.scheduledAt;
    }
    /**
     * Gets the sentCount property value. The sentCount property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getSentCount() {
        return this.sentCount;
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("attempt", this.getAttempt());
        writer.writeStringValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("destinationId", this.getDestinationId());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("message", this.getMessage());
        writer.writeStringValue("organisation", this.getOrganisation());
        writer.writeIntegerValue("responseCode", this.getResponseCode());
        writer.writeBooleanValue("responseReceived", this.getResponseReceived());
        writer.writeStringValue("scheduledAt", this.getScheduledAt());
        writer.writeIntegerValue("sentCount", this.getSentCount());
        writer.writeObjectValue("status", this.getStatus());
        writer.writeStringValue("updatedAt", this.getUpdatedAt());
    }
    /**
     * Sets the attempt property value. The attempt property
     * @param value Value to set for the attempt property.
     */
    public void setAttempt(@jakarta.annotation.Nullable final Integer value) {
        this.attempt = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final String value) {
        this.createdAt = value;
    }
    /**
     * Sets the destinationId property value. The destinationId property
     * @param value Value to set for the destinationId property.
     */
    public void setDestinationId(@jakarta.annotation.Nullable final String value) {
        this.destinationId = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the message property value. The message property
     * @param value Value to set for the message property.
     */
    public void setMessage(@jakarta.annotation.Nullable final String value) {
        this.message = value;
    }
    /**
     * Sets the organisation property value. The organisation property
     * @param value Value to set for the organisation property.
     */
    public void setOrganisation(@jakarta.annotation.Nullable final String value) {
        this.organisation = value;
    }
    /**
     * Sets the responseCode property value. The responseCode property
     * @param value Value to set for the responseCode property.
     */
    public void setResponseCode(@jakarta.annotation.Nullable final Integer value) {
        this.responseCode = value;
    }
    /**
     * Sets the responseReceived property value. The responseReceived property
     * @param value Value to set for the responseReceived property.
     */
    public void setResponseReceived(@jakarta.annotation.Nullable final Boolean value) {
        this.responseReceived = value;
    }
    /**
     * Sets the scheduledAt property value. The scheduledAt property
     * @param value Value to set for the scheduledAt property.
     */
    public void setScheduledAt(@jakarta.annotation.Nullable final String value) {
        this.scheduledAt = value;
    }
    /**
     * Sets the sentCount property value. The sentCount property
     * @param value Value to set for the sentCount property.
     */
    public void setSentCount(@jakarta.annotation.Nullable final Integer value) {
        this.sentCount = value;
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
}
