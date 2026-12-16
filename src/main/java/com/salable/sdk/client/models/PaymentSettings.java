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
public class PaymentSettings implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The default_mandate property
     */
    private UntypedNode defaultMandate;
    /**
     * The payment_method_options property
     */
    private PaymentMethodOptions paymentMethodOptions;
    /**
     * The payment_method_types property
     */
    private UntypedNode paymentMethodTypes;
    /**
     * Instantiates a new {@link PaymentSettings} and sets the default values.
     */
    public PaymentSettings() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PaymentSettings}
     */
    @jakarta.annotation.Nonnull
    public static PaymentSettings createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PaymentSettings();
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
     * Gets the default_mandate property value. The default_mandate property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getDefaultMandate() {
        return this.defaultMandate;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("default_mandate", (n) -> { this.setDefaultMandate(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("payment_method_options", (n) -> { this.setPaymentMethodOptions(n.getObjectValue(PaymentMethodOptions::createFromDiscriminatorValue)); });
        deserializerMap.put("payment_method_types", (n) -> { this.setPaymentMethodTypes(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the payment_method_options property value. The payment_method_options property
     * @return a {@link PaymentMethodOptions}
     */
    @jakarta.annotation.Nullable
    public PaymentMethodOptions getPaymentMethodOptions() {
        return this.paymentMethodOptions;
    }
    /**
     * Gets the payment_method_types property value. The payment_method_types property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getPaymentMethodTypes() {
        return this.paymentMethodTypes;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("default_mandate", this.getDefaultMandate());
        writer.writeObjectValue("payment_method_options", this.getPaymentMethodOptions());
        writer.writeObjectValue("payment_method_types", this.getPaymentMethodTypes());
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
     * Sets the default_mandate property value. The default_mandate property
     * @param value Value to set for the default_mandate property.
     */
    public void setDefaultMandate(@jakarta.annotation.Nullable final UntypedNode value) {
        this.defaultMandate = value;
    }
    /**
     * Sets the payment_method_options property value. The payment_method_options property
     * @param value Value to set for the payment_method_options property.
     */
    public void setPaymentMethodOptions(@jakarta.annotation.Nullable final PaymentMethodOptions value) {
        this.paymentMethodOptions = value;
    }
    /**
     * Sets the payment_method_types property value. The payment_method_types property
     * @param value Value to set for the payment_method_types property.
     */
    public void setPaymentMethodTypes(@jakarta.annotation.Nullable final UntypedNode value) {
        this.paymentMethodTypes = value;
    }
}
