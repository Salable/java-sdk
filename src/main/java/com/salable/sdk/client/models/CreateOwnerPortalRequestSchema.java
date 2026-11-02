package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CreateOwnerPortalRequestSchema implements Parsable {
    /**
     * The portal features to enable for this session.
     */
    private CreateOwnerPortalRequestSchemaFeatures features;
    /**
     * The URL to redirect customers to after they have finished managing their subscription in the portal.
     */
    private String returnUrl;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CreateOwnerPortalRequestSchema}
     */
    @jakarta.annotation.Nonnull
    public static CreateOwnerPortalRequestSchema createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CreateOwnerPortalRequestSchema();
    }
    /**
     * Gets the features property value. The portal features to enable for this session.
     * @return a {@link CreateOwnerPortalRequestSchemaFeatures}
     */
    @jakarta.annotation.Nullable
    public CreateOwnerPortalRequestSchemaFeatures getFeatures() {
        return this.features;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("features", (n) -> { this.setFeatures(n.getObjectValue(CreateOwnerPortalRequestSchemaFeatures::createFromDiscriminatorValue)); });
        deserializerMap.put("returnUrl", (n) -> { this.setReturnUrl(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the returnUrl property value. The URL to redirect customers to after they have finished managing their subscription in the portal.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReturnUrl() {
        return this.returnUrl;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("features", this.getFeatures());
        writer.writeStringValue("returnUrl", this.getReturnUrl());
    }
    /**
     * Sets the features property value. The portal features to enable for this session.
     * @param value Value to set for the features property.
     */
    public void setFeatures(@jakarta.annotation.Nullable final CreateOwnerPortalRequestSchemaFeatures value) {
        this.features = value;
    }
    /**
     * Sets the returnUrl property value. The URL to redirect customers to after they have finished managing their subscription in the portal.
     * @param value Value to set for the returnUrl property.
     */
    public void setReturnUrl(@jakarta.annotation.Nullable final String value) {
        this.returnUrl = value;
    }
}
