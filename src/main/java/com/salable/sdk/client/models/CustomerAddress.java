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
public class CustomerAddress implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The city property
     */
    private UntypedNode city;
    /**
     * The country property
     */
    private String country;
    /**
     * The line1 property
     */
    private UntypedNode line1;
    /**
     * The line2 property
     */
    private UntypedNode line2;
    /**
     * The postal_code property
     */
    private String postalCode;
    /**
     * The state property
     */
    private UntypedNode state;
    /**
     * Instantiates a new {@link CustomerAddress} and sets the default values.
     */
    public CustomerAddress() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CustomerAddress}
     */
    @jakarta.annotation.Nonnull
    public static CustomerAddress createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CustomerAddress();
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
     * Gets the city property value. The city property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getCity() {
        return this.city;
    }
    /**
     * Gets the country property value. The country property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCountry() {
        return this.country;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("city", (n) -> { this.setCity(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("country", (n) -> { this.setCountry(n.getStringValue()); });
        deserializerMap.put("line1", (n) -> { this.setLine1(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("line2", (n) -> { this.setLine2(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("postal_code", (n) -> { this.setPostalCode(n.getStringValue()); });
        deserializerMap.put("state", (n) -> { this.setState(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the line1 property value. The line1 property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getLine1() {
        return this.line1;
    }
    /**
     * Gets the line2 property value. The line2 property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getLine2() {
        return this.line2;
    }
    /**
     * Gets the postal_code property value. The postal_code property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPostalCode() {
        return this.postalCode;
    }
    /**
     * Gets the state property value. The state property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getState() {
        return this.state;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("city", this.getCity());
        writer.writeStringValue("country", this.getCountry());
        writer.writeObjectValue("line1", this.getLine1());
        writer.writeObjectValue("line2", this.getLine2());
        writer.writeStringValue("postal_code", this.getPostalCode());
        writer.writeObjectValue("state", this.getState());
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
     * Sets the city property value. The city property
     * @param value Value to set for the city property.
     */
    public void setCity(@jakarta.annotation.Nullable final UntypedNode value) {
        this.city = value;
    }
    /**
     * Sets the country property value. The country property
     * @param value Value to set for the country property.
     */
    public void setCountry(@jakarta.annotation.Nullable final String value) {
        this.country = value;
    }
    /**
     * Sets the line1 property value. The line1 property
     * @param value Value to set for the line1 property.
     */
    public void setLine1(@jakarta.annotation.Nullable final UntypedNode value) {
        this.line1 = value;
    }
    /**
     * Sets the line2 property value. The line2 property
     * @param value Value to set for the line2 property.
     */
    public void setLine2(@jakarta.annotation.Nullable final UntypedNode value) {
        this.line2 = value;
    }
    /**
     * Sets the postal_code property value. The postal_code property
     * @param value Value to set for the postal_code property.
     */
    public void setPostalCode(@jakarta.annotation.Nullable final String value) {
        this.postalCode = value;
    }
    /**
     * Sets the state property value. The state property
     * @param value Value to set for the state property.
     */
    public void setState(@jakarta.annotation.Nullable final UntypedNode value) {
        this.state = value;
    }
}
