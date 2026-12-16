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
public class CreateCartRequestSchema implements Parsable {
    /**
     * The case-insensitive three-letter ISO 4217 currency code for the cart. Input is normalized to canonical uppercase. If currency is not provided and all line items have the same default currency, the cart will use Geolocation.
     */
    private CreateCartRequestSchemaCurrency currency;
    /**
     * The billing interval for the cart. If set to one of `day`, `week`, `month`, `year`. Must be set alongside `intervalCount`. If set to `null` the cart will be treated as a one off purchase.
     */
    private CreateCartRequestSchemaInterval interval;
    /**
     * The number of intervals between billing cycles. Must be set if `interval` is not `null`.
     */
    private Double intervalCount;
    /**
     * An owner is the tenant a subscription, cart, receipt, or usage record belongs to. Usually a team, organization, or workspace ID, or the user ID for single-user products.
     */
    private String owner;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CreateCartRequestSchema}
     */
    @jakarta.annotation.Nonnull
    public static CreateCartRequestSchema createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CreateCartRequestSchema();
    }
    /**
     * Gets the currency property value. The case-insensitive three-letter ISO 4217 currency code for the cart. Input is normalized to canonical uppercase. If currency is not provided and all line items have the same default currency, the cart will use Geolocation.
     * @return a {@link CreateCartRequestSchemaCurrency}
     */
    @jakarta.annotation.Nullable
    public CreateCartRequestSchemaCurrency getCurrency() {
        return this.currency;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getEnumValue(CreateCartRequestSchemaCurrency::forValue)); });
        deserializerMap.put("interval", (n) -> { this.setInterval(n.getObjectValue(CreateCartRequestSchemaInterval::createFromDiscriminatorValue)); });
        deserializerMap.put("intervalCount", (n) -> { this.setIntervalCount(n.getDoubleValue()); });
        deserializerMap.put("owner", (n) -> { this.setOwner(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the interval property value. The billing interval for the cart. If set to one of `day`, `week`, `month`, `year`. Must be set alongside `intervalCount`. If set to `null` the cart will be treated as a one off purchase.
     * @return a {@link CreateCartRequestSchemaInterval}
     */
    @jakarta.annotation.Nullable
    public CreateCartRequestSchemaInterval getInterval() {
        return this.interval;
    }
    /**
     * Gets the intervalCount property value. The number of intervals between billing cycles. Must be set if `interval` is not `null`.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getIntervalCount() {
        return this.intervalCount;
    }
    /**
     * Gets the owner property value. An owner is the tenant a subscription, cart, receipt, or usage record belongs to. Usually a team, organization, or workspace ID, or the user ID for single-user products.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOwner() {
        return this.owner;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("currency", this.getCurrency());
        writer.writeObjectValue("interval", this.getInterval());
        writer.writeDoubleValue("intervalCount", this.getIntervalCount());
        writer.writeStringValue("owner", this.getOwner());
    }
    /**
     * Sets the currency property value. The case-insensitive three-letter ISO 4217 currency code for the cart. Input is normalized to canonical uppercase. If currency is not provided and all line items have the same default currency, the cart will use Geolocation.
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final CreateCartRequestSchemaCurrency value) {
        this.currency = value;
    }
    /**
     * Sets the interval property value. The billing interval for the cart. If set to one of `day`, `week`, `month`, `year`. Must be set alongside `intervalCount`. If set to `null` the cart will be treated as a one off purchase.
     * @param value Value to set for the interval property.
     */
    public void setInterval(@jakarta.annotation.Nullable final CreateCartRequestSchemaInterval value) {
        this.interval = value;
    }
    /**
     * Sets the intervalCount property value. The number of intervals between billing cycles. Must be set if `interval` is not `null`.
     * @param value Value to set for the intervalCount property.
     */
    public void setIntervalCount(@jakarta.annotation.Nullable final Double value) {
        this.intervalCount = value;
    }
    /**
     * Sets the owner property value. An owner is the tenant a subscription, cart, receipt, or usage record belongs to. Usually a team, organization, or workspace ID, or the user ID for single-user products.
     * @param value Value to set for the owner property.
     */
    public void setOwner(@jakarta.annotation.Nullable final String value) {
        this.owner = value;
    }
    /**
     * Composed type wrapper for classes {@link CreateCartRequestSchemaIntervalMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class CreateCartRequestSchemaInterval implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link CreateCartRequestSchemaIntervalMember1}
         */
        private CreateCartRequestSchemaIntervalMember1 createCartRequestSchemaIntervalMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link CreateCartRequestSchemaInterval}
         */
        @jakarta.annotation.Nonnull
        public static CreateCartRequestSchemaInterval createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final CreateCartRequestSchemaInterval result = new CreateCartRequestSchemaInterval();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setCreateCartRequestSchemaIntervalMember1(new CreateCartRequestSchemaIntervalMember1());
            }
            return result;
        }
        /**
         * Gets the CreateCartRequestSchema_intervalMember1 property value. Composed type representation for type {@link CreateCartRequestSchemaIntervalMember1}
         * @return a {@link CreateCartRequestSchemaIntervalMember1}
         */
        @jakarta.annotation.Nullable
        public CreateCartRequestSchemaIntervalMember1 getCreateCartRequestSchemaIntervalMember1() {
            return this.createCartRequestSchemaIntervalMember1;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getCreateCartRequestSchemaIntervalMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getCreateCartRequestSchemaIntervalMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            } else {
                writer.writeObjectValue(null, this.getCreateCartRequestSchemaIntervalMember1());
            }
        }
        /**
         * Sets the CreateCartRequestSchema_intervalMember1 property value. Composed type representation for type {@link CreateCartRequestSchemaIntervalMember1}
         * @param value Value to set for the CreateCartRequestSchema_intervalMember1 property.
         */
        public void setCreateCartRequestSchemaIntervalMember1(@jakarta.annotation.Nullable final CreateCartRequestSchemaIntervalMember1 value) {
            this.createCartRequestSchemaIntervalMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
}
