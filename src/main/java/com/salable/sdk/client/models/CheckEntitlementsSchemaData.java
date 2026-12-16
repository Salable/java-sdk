package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CheckEntitlementsSchemaData implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The entitlements property
     */
    private java.util.List<DataEntitlements> entitlements;
    /**
     * The signature property
     */
    private String signature;
    /**
     * Instantiates a new {@link CheckEntitlementsSchemaData} and sets the default values.
     */
    public CheckEntitlementsSchemaData() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CheckEntitlementsSchemaData}
     */
    @jakarta.annotation.Nonnull
    public static CheckEntitlementsSchemaData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CheckEntitlementsSchemaData();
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
     * Gets the entitlements property value. The entitlements property
     * @return a {@link java.util.List<DataEntitlements>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<DataEntitlements> getEntitlements() {
        return this.entitlements;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("entitlements", (n) -> { this.setEntitlements(n.getCollectionOfObjectValues(DataEntitlements::createFromDiscriminatorValue)); });
        deserializerMap.put("signature", (n) -> { this.setSignature(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the signature property value. The signature property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSignature() {
        return this.signature;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("entitlements", this.getEntitlements());
        writer.writeStringValue("signature", this.getSignature());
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
     * Sets the entitlements property value. The entitlements property
     * @param value Value to set for the entitlements property.
     */
    public void setEntitlements(@jakarta.annotation.Nullable final java.util.List<DataEntitlements> value) {
        this.entitlements = value;
    }
    /**
     * Sets the signature property value. The signature property
     * @param value Value to set for the signature property.
     */
    public void setSignature(@jakarta.annotation.Nullable final String value) {
        this.signature = value;
    }
}
