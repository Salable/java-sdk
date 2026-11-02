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
public class ApiSubscriptionPlansIdGetData implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The createdAt property
     */
    private String createdAt;
    /**
     * The expiryDate property
     */
    private String expiryDate;
    /**
     * The group property
     */
    private GetDataGroup group;
    /**
     * The groupId property
     */
    private String groupId;
    /**
     * The id property
     */
    private String id;
    /**
     * The organisation property
     */
    private String organisation;
    /**
     * The owner property
     */
    private GetDataOwner owner;
    /**
     * The ownerId property
     */
    private String ownerId;
    /**
     * The plan property
     */
    private ApiSubscriptionPlansIdGetDataPlan plan;
    /**
     * The planId property
     */
    private String planId;
    /**
     * The seats property
     */
    private Integer seats;
    /**
     * The status property
     */
    private UntypedNode status;
    /**
     * The subscription property
     */
    private GetDataSubscription subscription;
    /**
     * The subscriptionId property
     */
    private String subscriptionId;
    /**
     * The subscriptionPlanLineItems property
     */
    private DataSubscriptionPlanLineItems subscriptionPlanLineItems;
    /**
     * The updatedAt property
     */
    private String updatedAt;
    /**
     * Instantiates a new {@link ApiSubscriptionPlansIdGetData} and sets the default values.
     */
    public ApiSubscriptionPlansIdGetData() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ApiSubscriptionPlansIdGetData}
     */
    @jakarta.annotation.Nonnull
    public static ApiSubscriptionPlansIdGetData createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ApiSubscriptionPlansIdGetData();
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
     * Gets the expiryDate property value. The expiryDate property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExpiryDate() {
        return this.expiryDate;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(16);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getStringValue()); });
        deserializerMap.put("expiryDate", (n) -> { this.setExpiryDate(n.getStringValue()); });
        deserializerMap.put("group", (n) -> { this.setGroup(n.getObjectValue(GetDataGroup::createFromDiscriminatorValue)); });
        deserializerMap.put("groupId", (n) -> { this.setGroupId(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("organisation", (n) -> { this.setOrganisation(n.getStringValue()); });
        deserializerMap.put("owner", (n) -> { this.setOwner(n.getObjectValue(GetDataOwner::createFromDiscriminatorValue)); });
        deserializerMap.put("ownerId", (n) -> { this.setOwnerId(n.getStringValue()); });
        deserializerMap.put("plan", (n) -> { this.setPlan(n.getObjectValue(ApiSubscriptionPlansIdGetDataPlan::createFromDiscriminatorValue)); });
        deserializerMap.put("planId", (n) -> { this.setPlanId(n.getStringValue()); });
        deserializerMap.put("seats", (n) -> { this.setSeats(n.getIntegerValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("subscription", (n) -> { this.setSubscription(n.getObjectValue(GetDataSubscription::createFromDiscriminatorValue)); });
        deserializerMap.put("subscriptionId", (n) -> { this.setSubscriptionId(n.getStringValue()); });
        deserializerMap.put("subscriptionPlanLineItems", (n) -> { this.setSubscriptionPlanLineItems(n.getObjectValue(DataSubscriptionPlanLineItems::createFromDiscriminatorValue)); });
        deserializerMap.put("updatedAt", (n) -> { this.setUpdatedAt(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the group property value. The group property
     * @return a {@link GetDataGroup}
     */
    @jakarta.annotation.Nullable
    public GetDataGroup getGroup() {
        return this.group;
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
     * Gets the organisation property value. The organisation property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOrganisation() {
        return this.organisation;
    }
    /**
     * Gets the owner property value. The owner property
     * @return a {@link GetDataOwner}
     */
    @jakarta.annotation.Nullable
    public GetDataOwner getOwner() {
        return this.owner;
    }
    /**
     * Gets the ownerId property value. The ownerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOwnerId() {
        return this.ownerId;
    }
    /**
     * Gets the plan property value. The plan property
     * @return a {@link ApiSubscriptionPlansIdGetDataPlan}
     */
    @jakarta.annotation.Nullable
    public ApiSubscriptionPlansIdGetDataPlan getPlan() {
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
     * Gets the seats property value. The seats property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getSeats() {
        return this.seats;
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
     * Gets the subscription property value. The subscription property
     * @return a {@link GetDataSubscription}
     */
    @jakarta.annotation.Nullable
    public GetDataSubscription getSubscription() {
        return this.subscription;
    }
    /**
     * Gets the subscriptionId property value. The subscriptionId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSubscriptionId() {
        return this.subscriptionId;
    }
    /**
     * Gets the subscriptionPlanLineItems property value. The subscriptionPlanLineItems property
     * @return a {@link DataSubscriptionPlanLineItems}
     */
    @jakarta.annotation.Nullable
    public DataSubscriptionPlanLineItems getSubscriptionPlanLineItems() {
        return this.subscriptionPlanLineItems;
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
        writer.writeStringValue("createdAt", this.getCreatedAt());
        writer.writeStringValue("expiryDate", this.getExpiryDate());
        writer.writeObjectValue("group", this.getGroup());
        writer.writeStringValue("groupId", this.getGroupId());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("organisation", this.getOrganisation());
        writer.writeObjectValue("owner", this.getOwner());
        writer.writeStringValue("ownerId", this.getOwnerId());
        writer.writeObjectValue("plan", this.getPlan());
        writer.writeStringValue("planId", this.getPlanId());
        writer.writeIntegerValue("seats", this.getSeats());
        writer.writeObjectValue("status", this.getStatus());
        writer.writeObjectValue("subscription", this.getSubscription());
        writer.writeStringValue("subscriptionId", this.getSubscriptionId());
        writer.writeObjectValue("subscriptionPlanLineItems", this.getSubscriptionPlanLineItems());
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
     * Sets the createdAt property value. The createdAt property
     * @param value Value to set for the createdAt property.
     */
    public void setCreatedAt(@jakarta.annotation.Nullable final String value) {
        this.createdAt = value;
    }
    /**
     * Sets the expiryDate property value. The expiryDate property
     * @param value Value to set for the expiryDate property.
     */
    public void setExpiryDate(@jakarta.annotation.Nullable final String value) {
        this.expiryDate = value;
    }
    /**
     * Sets the group property value. The group property
     * @param value Value to set for the group property.
     */
    public void setGroup(@jakarta.annotation.Nullable final GetDataGroup value) {
        this.group = value;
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
     * Sets the organisation property value. The organisation property
     * @param value Value to set for the organisation property.
     */
    public void setOrganisation(@jakarta.annotation.Nullable final String value) {
        this.organisation = value;
    }
    /**
     * Sets the owner property value. The owner property
     * @param value Value to set for the owner property.
     */
    public void setOwner(@jakarta.annotation.Nullable final GetDataOwner value) {
        this.owner = value;
    }
    /**
     * Sets the ownerId property value. The ownerId property
     * @param value Value to set for the ownerId property.
     */
    public void setOwnerId(@jakarta.annotation.Nullable final String value) {
        this.ownerId = value;
    }
    /**
     * Sets the plan property value. The plan property
     * @param value Value to set for the plan property.
     */
    public void setPlan(@jakarta.annotation.Nullable final ApiSubscriptionPlansIdGetDataPlan value) {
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
     * Sets the seats property value. The seats property
     * @param value Value to set for the seats property.
     */
    public void setSeats(@jakarta.annotation.Nullable final Integer value) {
        this.seats = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final UntypedNode value) {
        this.status = value;
    }
    /**
     * Sets the subscription property value. The subscription property
     * @param value Value to set for the subscription property.
     */
    public void setSubscription(@jakarta.annotation.Nullable final GetDataSubscription value) {
        this.subscription = value;
    }
    /**
     * Sets the subscriptionId property value. The subscriptionId property
     * @param value Value to set for the subscriptionId property.
     */
    public void setSubscriptionId(@jakarta.annotation.Nullable final String value) {
        this.subscriptionId = value;
    }
    /**
     * Sets the subscriptionPlanLineItems property value. The subscriptionPlanLineItems property
     * @param value Value to set for the subscriptionPlanLineItems property.
     */
    public void setSubscriptionPlanLineItems(@jakarta.annotation.Nullable final DataSubscriptionPlanLineItems value) {
        this.subscriptionPlanLineItems = value;
    }
    /**
     * Sets the updatedAt property value. The updatedAt property
     * @param value Value to set for the updatedAt property.
     */
    public void setUpdatedAt(@jakarta.annotation.Nullable final String value) {
        this.updatedAt = value;
    }
}
