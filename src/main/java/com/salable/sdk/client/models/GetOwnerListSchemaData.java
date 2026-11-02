package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class GetOwnerListSchemaData implements Parsable {
    /**
     * The createdAt property
     */
    private String createdAt;
    /**
     * The emailAddress property
     */
    private String emailAddress;
    /**
     * The id property
     */
    private String id;
    /**
     * The organisation property
     */
    private String organisation;
    /**
     * The receipts property
     */
    private ReceiptsList receipts;
    /**
     * The stripeCustomerId property
     */
    private String stripeCustomerId;
    /**
     * The subscriptions property
     */
    private SubscriptionsList subscriptions;
    /**
     * The updatedAt property
     */
    private String updatedAt;
    /**
     * The value property
     */
    private String value;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link GetOwnerListSchemaData}
     */
    @jakarta.annotation.Nonnull
    public static GetOwnerListSchemaData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new GetOwnerListSchemaData();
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
     * Gets the emailAddress property value. The emailAddress property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEmailAddress() {
        return this.emailAddress;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getStringValue()); });
        deserializerMap.put("emailAddress", (n) -> { this.setEmailAddress(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("organisation", (n) -> { this.setOrganisation(n.getStringValue()); });
        deserializerMap.put("receipts", (n) -> { this.setReceipts(n.getObjectValue(ReceiptsList::createFromDiscriminatorValue)); });
        deserializerMap.put("stripeCustomerId", (n) -> { this.setStripeCustomerId(n.getStringValue()); });
        deserializerMap.put("subscriptions", (n) -> { this.setSubscriptions(n.getObjectValue(SubscriptionsList::createFromDiscriminatorValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getStringValue()); });
        deserializerMap.put("value", (n) -> { this.setValue(n.getStringValue()); });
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
     * Gets the receipts property value. The receipts property
     * @return a {@link ReceiptsList}
     */
    @jakarta.annotation.Nullable
    public ReceiptsList getReceipts() {
        return this.receipts;
    }
    /**
     * Gets the stripeCustomerId property value. The stripeCustomerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getStripeCustomerId() {
        return this.stripeCustomerId;
    }
    /**
     * Gets the subscriptions property value. The subscriptions property
     * @return a {@link SubscriptionsList}
     */
    @jakarta.annotation.Nullable
    public SubscriptionsList getSubscriptions() {
        return this.subscriptions;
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
     * Gets the value property value. The value property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getValue() {
        return this.value;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("emailAddress", this.getEmailAddress());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("organisation", this.getOrganisation());
        writer.writeObjectValue("receipts", this.getReceipts());
        writer.writeStringValue("stripeCustomerId", this.getStripeCustomerId());
        writer.writeObjectValue("subscriptions", this.getSubscriptions());
        writer.writeStringValue("updatedAt", this.getUpdatedAt());
        writer.writeStringValue("value", this.getValue());
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final String value) {
        this.createdAt = value;
    }
    /**
     * Sets the emailAddress property value. The emailAddress property
     * @param value Value to set for the emailAddress property.
     */
    public void setEmailAddress(@jakarta.annotation.Nullable final String value) {
        this.emailAddress = value;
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
     * Sets the receipts property value. The receipts property
     * @param value Value to set for the receipts property.
     */
    public void setReceipts(@jakarta.annotation.Nullable final ReceiptsList value) {
        this.receipts = value;
    }
    /**
     * Sets the stripeCustomerId property value. The stripeCustomerId property
     * @param value Value to set for the stripeCustomerId property.
     */
    public void setStripeCustomerId(@jakarta.annotation.Nullable final String value) {
        this.stripeCustomerId = value;
    }
    /**
     * Sets the subscriptions property value. The subscriptions property
     * @param value Value to set for the subscriptions property.
     */
    public void setSubscriptions(@jakarta.annotation.Nullable final SubscriptionsList value) {
        this.subscriptions = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final String value) {
        this.updatedAt = value;
    }
    /**
     * Sets the value property value. The value property
     * @param value Value to set for the value property.
     */
    public void setValue(@jakarta.annotation.Nullable final String value) {
        this.value = value;
    }
}
