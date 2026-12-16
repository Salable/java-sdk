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
public class StatusTransitions implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The finalized_at property
     */
    private Integer finalizedAt;
    /**
     * The marked_uncollectible_at property
     */
    private UntypedNode markedUncollectibleAt;
    /**
     * The paid_at property
     */
    private Integer paidAt;
    /**
     * The voided_at property
     */
    private UntypedNode voidedAt;
    /**
     * Instantiates a new {@link StatusTransitions} and sets the default values.
     */
    public StatusTransitions() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link StatusTransitions}
     */
    @jakarta.annotation.Nonnull
    public static StatusTransitions createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new StatusTransitions();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("finalized_at", (n) -> { this.setFinalizedAt(n.getIntegerValue()); });
        deserializerMap.put("marked_uncollectible_at", (n) -> { this.setMarkedUncollectibleAt(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("paid_at", (n) -> { this.setPaidAt(n.getIntegerValue()); });
        deserializerMap.put("voided_at", (n) -> { this.setVoidedAt(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the finalized_at property value. The finalized_at property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getFinalizedAt() {
        return this.finalizedAt;
    }
    /**
     * Gets the marked_uncollectible_at property value. The marked_uncollectible_at property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getMarkedUncollectibleAt() {
        return this.markedUncollectibleAt;
    }
    /**
     * Gets the paid_at property value. The paid_at property
     * @return a {@link Integer}
     */
    @jakarta.annotation.Nullable
    public Integer getPaidAt() {
        return this.paidAt;
    }
    /**
     * Gets the voided_at property value. The voided_at property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getVoidedAt() {
        return this.voidedAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeIntegerValue("finalized_at", this.getFinalizedAt());
        writer.writeObjectValue("marked_uncollectible_at", this.getMarkedUncollectibleAt());
        writer.writeIntegerValue("paid_at", this.getPaidAt());
        writer.writeObjectValue("voided_at", this.getVoidedAt());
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
     * Sets the finalized_at property value. The finalized_at property
     * @param value Value to set for the finalized_at property.
     */
    public void setFinalizedAt(@jakarta.annotation.Nullable final Integer value) {
        this.finalizedAt = value;
    }
    /**
     * Sets the marked_uncollectible_at property value. The marked_uncollectible_at property
     * @param value Value to set for the marked_uncollectible_at property.
     */
    public void setMarkedUncollectibleAt(@jakarta.annotation.Nullable final UntypedNode value) {
        this.markedUncollectibleAt = value;
    }
    /**
     * Sets the paid_at property value. The paid_at property
     * @param value Value to set for the paid_at property.
     */
    public void setPaidAt(@jakarta.annotation.Nullable final Integer value) {
        this.paidAt = value;
    }
    /**
     * Sets the voided_at property value. The voided_at property
     * @param value Value to set for the voided_at property.
     */
    public void setVoidedAt(@jakarta.annotation.Nullable final UntypedNode value) {
        this.voidedAt = value;
    }
}
