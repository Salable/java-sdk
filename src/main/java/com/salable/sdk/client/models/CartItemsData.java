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
public class CartItemsData implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The cartId property
     */
    private String cartId;
    /**
     * The createdAt property
     */
    private String createdAt;
    /**
     * The granteeId property
     */
    private String granteeId;
    /**
     * The groupId property
     */
    private String groupId;
    /**
     * The id property
     */
    private String id;
    /**
     * The metadata property
     */
    private UntypedNode metadata;
    /**
     * The organisation property
     */
    private String organisation;
    /**
     * The plan property
     */
    private Plan plan;
    /**
     * The planId property
     */
    private String planId;
    /**
     * The updatedAt property
     */
    private String updatedAt;
    /**
     * Instantiates a new {@link CartItemsData} and sets the default values.
     */
    public CartItemsData() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CartItemsData}
     */
    @jakarta.annotation.Nonnull
    public static CartItemsData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CartItemsData();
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
     * Gets the cartId property value. The cartId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCartId() {
        return this.cartId;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("cartId", (n) -> { this.setCartId(n.getStringValue()); });
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getStringValue()); });
        deserializerMap.put("granteeId", (n) -> { this.setGranteeId(n.getStringValue()); });
        deserializerMap.put("groupId", (n) -> { this.setGroupId(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("metadata", (n) -> { this.setMetadata(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("organisation", (n) -> { this.setOrganisation(n.getStringValue()); });
        deserializerMap.put("plan", (n) -> { this.setPlan(n.getObjectValue(Plan::createFromDiscriminatorValue)); });
        deserializerMap.put("planId", (n) -> { this.setPlanId(n.getStringValue()); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the granteeId property value. The granteeId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getGranteeId() {
        return this.granteeId;
    }
    /**
     * Gets the groupId property value. The groupId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getGroupId() {
        return this.groupId;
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
     * Gets the metadata property value. The metadata property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getMetadata() {
        return this.metadata;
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
     * Gets the plan property value. The plan property
     * @return a {@link Plan}
     */
    @jakarta.annotation.Nullable
    public Plan getPlan() {
        return this.plan;
    }
    /**
     * Gets the planId property value. The planId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPlanId() {
        return this.planId;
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
        writer.writeStringValue("cartId", this.getCartId());
        writer.writeStringValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("granteeId", this.getGranteeId());
        writer.writeStringValue("groupId", this.getGroupId());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("metadata", this.getMetadata());
        writer.writeStringValue("organisation", this.getOrganisation());
        writer.writeObjectValue("plan", this.getPlan());
        writer.writeStringValue("planId", this.getPlanId());
        writer.writeStringValue("updatedAt", this.getUpdatedAt());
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
     * Sets the cartId property value. The cartId property
     * @param value Value to set for the cartId property.
     */
    public void setCartId(@jakarta.annotation.Nullable final String value) {
        this.cartId = value;
    }
    /**
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final String value) {
        this.createdAt = value;
    }
    /**
     * Sets the granteeId property value. The granteeId property
     * @param value Value to set for the granteeId property.
     */
    public void setGranteeId(@jakarta.annotation.Nullable final String value) {
        this.granteeId = value;
    }
    /**
     * Sets the groupId property value. The groupId property
     * @param value Value to set for the groupId property.
     */
    public void setGroupId(@jakarta.annotation.Nullable final String value) {
        this.groupId = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the metadata property value. The metadata property
     * @param value Value to set for the metadata property.
     */
    public void setMetadata(@jakarta.annotation.Nullable final UntypedNode value) {
        this.metadata = value;
    }
    /**
     * Sets the organisation property value. The organisation property
     * @param value Value to set for the organisation property.
     */
    public void setOrganisation(@jakarta.annotation.Nullable final String value) {
        this.organisation = value;
    }
    /**
     * Sets the plan property value. The plan property
     * @param value Value to set for the plan property.
     */
    public void setPlan(@jakarta.annotation.Nullable final Plan value) {
        this.plan = value;
    }
    /**
     * Sets the planId property value. The planId property
     * @param value Value to set for the planId property.
     */
    public void setPlanId(@jakarta.annotation.Nullable final String value) {
        this.planId = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final String value) {
        this.updatedAt = value;
    }
}
