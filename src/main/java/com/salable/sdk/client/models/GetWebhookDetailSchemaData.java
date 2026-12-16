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
public class GetWebhookDetailSchemaData implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private String createdAt;
    /**
     * The description property
     */
    private String description;
    /**
     * The destinations property
     */
    private GetWebhookDetailSchemaDataDestinationsList destinations;
    /**
     * The disabledAt property
     */
    private String disabledAt;
    /**
     * The eventTypes property
     */
    private GetWebhookDetailSchemaDataEventTypesList eventTypes;
    /**
     * The id property
     */
    private String id;
    /**
     * The name property
     */
    private String name;
    /**
     * The organisation property
     */
    private String organisation;
    /**
     * The secret property
     */
    private UntypedNode secret;
    /**
     * The updatedAt property
     */
    private String updatedAt;
    /**
     * The url property
     */
    private String url;
    /**
     * Instantiates a new {@link GetWebhookDetailSchemaData} and sets the default values.
     */
    public GetWebhookDetailSchemaData() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link GetWebhookDetailSchemaData}
     */
    @jakarta.annotation.Nonnull
    public static GetWebhookDetailSchemaData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new GetWebhookDetailSchemaData();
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
     * Gets the description property value. The description property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescription() {
        return this.description;
    }
    /**
     * Gets the destinations property value. The destinations property
     * @return a {@link GetWebhookDetailSchemaDataDestinationsList}
     */
    @jakarta.annotation.Nullable
    public GetWebhookDetailSchemaDataDestinationsList getDestinations() {
        return this.destinations;
    }
    /**
     * Gets the disabledAt property value. The disabledAt property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDisabledAt() {
        return this.disabledAt;
    }
    /**
     * Gets the eventTypes property value. The eventTypes property
     * @return a {@link GetWebhookDetailSchemaDataEventTypesList}
     */
    @jakarta.annotation.Nullable
    public GetWebhookDetailSchemaDataEventTypesList getEventTypes() {
        return this.eventTypes;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(11);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getStringValue()); });
        deserializerMap.put("description", (n) -> { this.setDescription(n.getStringValue()); });
        deserializerMap.put("destinations", (n) -> { this.setDestinations(n.getObjectValue(GetWebhookDetailSchemaDataDestinationsList::createFromDiscriminatorValue)); });
        deserializerMap.put("disabledAt", (n) -> { this.setDisabledAt(n.getStringValue()); });
        deserializerMap.put("eventTypes", (n) -> { this.setEventTypes(n.getObjectValue(GetWebhookDetailSchemaDataEventTypesList::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("organisation", (n) -> { this.setOrganisation(n.getStringValue()); });
        deserializerMap.put("secret", (n) -> { this.setSecret(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getStringValue()); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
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
     * Gets the secret property value. The secret property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getSecret() {
        return this.secret;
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
     * Gets the url property value. The url property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUrl() {
        return this.url;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("description", this.getDescription());
        writer.writeObjectValue("destinations", this.getDestinations());
        writer.writeStringValue("disabledAt", this.getDisabledAt());
        writer.writeObjectValue("eventTypes", this.getEventTypes());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("name", this.getName());
        writer.writeStringValue("organisation", this.getOrganisation());
        writer.writeObjectValue("secret", this.getSecret());
        writer.writeStringValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("url", this.getUrl());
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
     * Sets the description property value. The description property
     * @param value Value to set for the description property.
     */
    public void setDescription(@jakarta.annotation.Nullable final String value) {
        this.description = value;
    }
    /**
     * Sets the destinations property value. The destinations property
     * @param value Value to set for the destinations property.
     */
    public void setDestinations(@jakarta.annotation.Nullable final GetWebhookDetailSchemaDataDestinationsList value) {
        this.destinations = value;
    }
    /**
     * Sets the disabledAt property value. The disabledAt property
     * @param value Value to set for the disabledAt property.
     */
    public void setDisabledAt(@jakarta.annotation.Nullable final String value) {
        this.disabledAt = value;
    }
    /**
     * Sets the eventTypes property value. The eventTypes property
     * @param value Value to set for the eventTypes property.
     */
    public void setEventTypes(@jakarta.annotation.Nullable final GetWebhookDetailSchemaDataEventTypesList value) {
        this.eventTypes = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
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
     * Sets the secret property value. The secret property
     * @param value Value to set for the secret property.
     */
    public void setSecret(@jakarta.annotation.Nullable final UntypedNode value) {
        this.secret = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final String value) {
        this.updatedAt = value;
    }
    /**
     * Sets the url property value. The url property
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final String value) {
        this.url = value;
    }
}
