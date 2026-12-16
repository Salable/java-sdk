package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class SubscriptionDetails implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The metadata property
     */
    private SubscriptionDetailsMetadata metadata;
    /**
     * The subscription property
     */
    private String subscription;
    /**
     * Instantiates a new {@link SubscriptionDetails} and sets the default values.
     */
    public SubscriptionDetails() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SubscriptionDetails}
     */
    @jakarta.annotation.Nonnull
    public static SubscriptionDetails createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SubscriptionDetails();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(SubscriptionDetailsMetadata::createFromDiscriminatorValue)); });
        deserializerMap.put("subscription", (n) -> { this.setSubscription(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the metadata property value. The metadata property
     * @return a {@link SubscriptionDetailsMetadata}
     */
    @jakarta.annotation.Nullable
    public SubscriptionDetailsMetadata getMetadata() {
        return this.metadata;
    }
    /**
     * Gets the subscription property value. The subscription property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSubscription() {
        return this.subscription;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("metadata", this.getMetadata());
        writer.writeStringValue("subscription", this.getSubscription());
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
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final SubscriptionDetailsMetadata value) {
        this.metadata = value;
    }
    /**
     * Sets the subscription property value. The subscription property
     * @param value Value to set for the subscription property.
     */
    public void setSubscription(@jakarta.annotation.Nullable final String value) {
        this.subscription = value;
    }
}
