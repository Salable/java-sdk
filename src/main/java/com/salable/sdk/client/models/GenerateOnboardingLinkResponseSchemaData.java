package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class GenerateOnboardingLinkResponseSchemaData implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The completionUrl property
     */
    private String completionUrl;
    /**
     * The refreshUrl property
     */
    private String refreshUrl;
    /**
     * The returnUrl property
     */
    private String returnUrl;
    /**
     * The url property
     */
    private String url;
    /**
     * Instantiates a new {@link GenerateOnboardingLinkResponseSchemaData} and sets the default values.
     */
    public GenerateOnboardingLinkResponseSchemaData() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link GenerateOnboardingLinkResponseSchemaData}
     */
    @jakarta.annotation.Nonnull
    public static GenerateOnboardingLinkResponseSchemaData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new GenerateOnboardingLinkResponseSchemaData();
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
     * Gets the completionUrl property value. The completionUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCompletionUrl() {
        return this.completionUrl;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("completionUrl", (n) -> { this.setCompletionUrl(n.getStringValue()); });
        deserializerMap.put("refreshUrl", (n) -> { this.setRefreshUrl(n.getStringValue()); });
        deserializerMap.put("returnUrl", (n) -> { this.setReturnUrl(n.getStringValue()); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the refreshUrl property value. The refreshUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRefreshUrl() {
        return this.refreshUrl;
    }
    /**
     * Gets the returnUrl property value. The returnUrl property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReturnUrl() {
        return this.returnUrl;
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
        writer.writeStringValue("completionUrl", this.getCompletionUrl());
        writer.writeStringValue("refreshUrl", this.getRefreshUrl());
        writer.writeStringValue("returnUrl", this.getReturnUrl());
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
     * Sets the completionUrl property value. The completionUrl property
     * @param value Value to set for the completionUrl property.
     */
    public void setCompletionUrl(@jakarta.annotation.Nullable final String value) {
        this.completionUrl = value;
    }
    /**
     * Sets the refreshUrl property value. The refreshUrl property
     * @param value Value to set for the refreshUrl property.
     */
    public void setRefreshUrl(@jakarta.annotation.Nullable final String value) {
        this.refreshUrl = value;
    }
    /**
     * Sets the returnUrl property value. The returnUrl property
     * @param value Value to set for the returnUrl property.
     */
    public void setReturnUrl(@jakarta.annotation.Nullable final String value) {
        this.returnUrl = value;
    }
    /**
     * Sets the url property value. The url property
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final String value) {
        this.url = value;
    }
}
