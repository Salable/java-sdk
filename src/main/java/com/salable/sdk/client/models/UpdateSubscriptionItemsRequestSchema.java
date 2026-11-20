package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class UpdateSubscriptionItemsRequestSchema implements Parsable {
    /**
     * The list of plan changes to apply to the subscription. Maximum of 100 items per request.
     */
    private java.util.List<UpdateSubscriptionItemsRequestSchemaItems> items;
    /**
     * Controls how Stripe handles proration when items change mid-billing-period. Required for paid subscriptions; not applicable to Salable-only subscriptions. One of `always_invoice`, `create_prorations`, `none`.
     */
    private UpdateSubscriptionItemsRequestSchemaProration proration;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link UpdateSubscriptionItemsRequestSchema}
     */
    @jakarta.annotation.Nonnull
    public static UpdateSubscriptionItemsRequestSchema createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new UpdateSubscriptionItemsRequestSchema();
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("items", (n) -> { this.setItems(n.getCollectionOfObjectValues(UpdateSubscriptionItemsRequestSchemaItems::createFromDiscriminatorValue)); });
        deserializerMap.put("proration", (n) -> { this.setProration(n.getEnumValue(UpdateSubscriptionItemsRequestSchemaProration::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the items property value. The list of plan changes to apply to the subscription. Maximum of 100 items per request.
     * @return a {@link java.util.List<UpdateSubscriptionItemsRequestSchemaItems>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<UpdateSubscriptionItemsRequestSchemaItems> getItems() {
        return this.items;
    }
    /**
     * Gets the proration property value. Controls how Stripe handles proration when items change mid-billing-period. Required for paid subscriptions; not applicable to Salable-only subscriptions. One of `always_invoice`, `create_prorations`, `none`.
     * @return a {@link UpdateSubscriptionItemsRequestSchemaProration}
     */
    @jakarta.annotation.Nullable
    public UpdateSubscriptionItemsRequestSchemaProration getProration() {
        return this.proration;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("items", this.getItems());
        writer.writeEnumValue("proration", this.getProration());
    }
    /**
     * Sets the items property value. The list of plan changes to apply to the subscription. Maximum of 100 items per request.
     * @param value Value to set for the items property.
     */
    public void setItems(@jakarta.annotation.Nullable final java.util.List<UpdateSubscriptionItemsRequestSchemaItems> value) {
        this.items = value;
    }
    /**
     * Sets the proration property value. Controls how Stripe handles proration when items change mid-billing-period. Required for paid subscriptions; not applicable to Salable-only subscriptions. One of `always_invoice`, `create_prorations`, `none`.
     * @param value Value to set for the proration property.
     */
    public void setProration(@jakarta.annotation.Nullable final UpdateSubscriptionItemsRequestSchemaProration value) {
        this.proration = value;
    }
    /**
     * Composed type wrapper for classes {@link UpdateSubscriptionItemsRequestSchemaAdd}, {@link UpdateSubscriptionItemsRequestSchemaRemove}, {@link UpdateSubscriptionItemsRequestSchemaReplace}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class UpdateSubscriptionItemsRequestSchemaItems implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link UpdateSubscriptionItemsRequestSchemaAdd}
         */
        private UpdateSubscriptionItemsRequestSchemaAdd updateSubscriptionItemsRequestSchemaAdd;
        /**
         * Composed type representation for type {@link UpdateSubscriptionItemsRequestSchemaRemove}
         */
        private UpdateSubscriptionItemsRequestSchemaRemove updateSubscriptionItemsRequestSchemaRemove;
        /**
         * Composed type representation for type {@link UpdateSubscriptionItemsRequestSchemaReplace}
         */
        private UpdateSubscriptionItemsRequestSchemaReplace updateSubscriptionItemsRequestSchemaReplace;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link UpdateSubscriptionItemsRequestSchemaItems}
         */
        @jakarta.annotation.Nonnull
        public static UpdateSubscriptionItemsRequestSchemaItems createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final UpdateSubscriptionItemsRequestSchemaItems result = new UpdateSubscriptionItemsRequestSchemaItems();
            result.setUpdateSubscriptionItemsRequestSchemaAdd(new UpdateSubscriptionItemsRequestSchemaAdd());
            result.setUpdateSubscriptionItemsRequestSchemaRemove(new UpdateSubscriptionItemsRequestSchemaRemove());
            result.setUpdateSubscriptionItemsRequestSchemaReplace(new UpdateSubscriptionItemsRequestSchemaReplace());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getUpdateSubscriptionItemsRequestSchemaAdd() != null || this.getUpdateSubscriptionItemsRequestSchemaRemove() != null || this.getUpdateSubscriptionItemsRequestSchemaReplace() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getUpdateSubscriptionItemsRequestSchemaAdd(), this.getUpdateSubscriptionItemsRequestSchemaRemove(), this.getUpdateSubscriptionItemsRequestSchemaReplace());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the UpdateSubscriptionItemsRequestSchemaAdd property value. Composed type representation for type {@link UpdateSubscriptionItemsRequestSchemaAdd}
         * @return a {@link UpdateSubscriptionItemsRequestSchemaAdd}
         */
        @jakarta.annotation.Nullable
        public UpdateSubscriptionItemsRequestSchemaAdd getUpdateSubscriptionItemsRequestSchemaAdd() {
            return this.updateSubscriptionItemsRequestSchemaAdd;
        }
        /**
         * Gets the UpdateSubscriptionItemsRequestSchemaRemove property value. Composed type representation for type {@link UpdateSubscriptionItemsRequestSchemaRemove}
         * @return a {@link UpdateSubscriptionItemsRequestSchemaRemove}
         */
        @jakarta.annotation.Nullable
        public UpdateSubscriptionItemsRequestSchemaRemove getUpdateSubscriptionItemsRequestSchemaRemove() {
            return this.updateSubscriptionItemsRequestSchemaRemove;
        }
        /**
         * Gets the UpdateSubscriptionItemsRequestSchemaReplace property value. Composed type representation for type {@link UpdateSubscriptionItemsRequestSchemaReplace}
         * @return a {@link UpdateSubscriptionItemsRequestSchemaReplace}
         */
        @jakarta.annotation.Nullable
        public UpdateSubscriptionItemsRequestSchemaReplace getUpdateSubscriptionItemsRequestSchemaReplace() {
            return this.updateSubscriptionItemsRequestSchemaReplace;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getUpdateSubscriptionItemsRequestSchemaAdd(), this.getUpdateSubscriptionItemsRequestSchemaRemove(), this.getUpdateSubscriptionItemsRequestSchemaReplace());
        }
        /**
         * Sets the UpdateSubscriptionItemsRequestSchemaAdd property value. Composed type representation for type {@link UpdateSubscriptionItemsRequestSchemaAdd}
         * @param value Value to set for the UpdateSubscriptionItemsRequestSchemaAdd property.
         */
        public void setUpdateSubscriptionItemsRequestSchemaAdd(@jakarta.annotation.Nullable final UpdateSubscriptionItemsRequestSchemaAdd value) {
            this.updateSubscriptionItemsRequestSchemaAdd = value;
        }
        /**
         * Sets the UpdateSubscriptionItemsRequestSchemaRemove property value. Composed type representation for type {@link UpdateSubscriptionItemsRequestSchemaRemove}
         * @param value Value to set for the UpdateSubscriptionItemsRequestSchemaRemove property.
         */
        public void setUpdateSubscriptionItemsRequestSchemaRemove(@jakarta.annotation.Nullable final UpdateSubscriptionItemsRequestSchemaRemove value) {
            this.updateSubscriptionItemsRequestSchemaRemove = value;
        }
        /**
         * Sets the UpdateSubscriptionItemsRequestSchemaReplace property value. Composed type representation for type {@link UpdateSubscriptionItemsRequestSchemaReplace}
         * @param value Value to set for the UpdateSubscriptionItemsRequestSchemaReplace property.
         */
        public void setUpdateSubscriptionItemsRequestSchemaReplace(@jakarta.annotation.Nullable final UpdateSubscriptionItemsRequestSchemaReplace value) {
            this.updateSubscriptionItemsRequestSchemaReplace = value;
        }
    }
}
