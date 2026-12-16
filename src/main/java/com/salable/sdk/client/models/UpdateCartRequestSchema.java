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
public class UpdateCartRequestSchema implements Parsable {
    /**
     * The cartItems property
     */
    private java.util.List<CartItems> cartItems;
    /**
     * The case-insensitive three-letter ISO 4217 currency code for the cart. Input is normalized to canonical uppercase. Omit this property to leave the currency unchanged, or set it to `null` to clear the cart currency.
     */
    private UpdateCartRequestSchemaCurrency currency;
    /**
     * An owner is the tenant a subscription, cart, receipt, or usage record belongs to. Usually a team, organization, or workspace ID, or the user ID for single-user products.
     */
    private String owner;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link UpdateCartRequestSchema}
     */
    @jakarta.annotation.Nonnull
    public static UpdateCartRequestSchema createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new UpdateCartRequestSchema();
    }
    /**
     * Gets the cartItems property value. The cartItems property
     * @return a {@link java.util.List<CartItems>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CartItems> getCartItems() {
        return this.cartItems;
    }
    /**
     * Gets the currency property value. The case-insensitive three-letter ISO 4217 currency code for the cart. Input is normalized to canonical uppercase. Omit this property to leave the currency unchanged, or set it to `null` to clear the cart currency.
     * @return a {@link UpdateCartRequestSchemaCurrency}
     */
    @jakarta.annotation.Nullable
    public UpdateCartRequestSchemaCurrency getCurrency() {
        return this.currency;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("cartItems", (n) -> { this.setCartItems(n.getCollectionOfObjectValues(CartItems::createFromDiscriminatorValue)); });
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getObjectValue(UpdateCartRequestSchemaCurrency::createFromDiscriminatorValue)); });
        deserializerMap.put("owner", (n) -> { this.setOwner(n.getStringValue()); });
        return deserializerMap;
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
        writer.writeCollectionOfObjectValues("cartItems", this.getCartItems());
        writer.writeObjectValue("currency", this.getCurrency());
        writer.writeStringValue("owner", this.getOwner());
    }
    /**
     * Sets the cartItems property value. The cartItems property
     * @param value Value to set for the cartItems property.
     */
    public void setCartItems(@jakarta.annotation.Nullable final java.util.List<CartItems> value) {
        this.cartItems = value;
    }
    /**
     * Sets the currency property value. The case-insensitive three-letter ISO 4217 currency code for the cart. Input is normalized to canonical uppercase. Omit this property to leave the currency unchanged, or set it to `null` to clear the cart currency.
     * @param value Value to set for the currency property.
     */
    public void setCurrency(@jakarta.annotation.Nullable final UpdateCartRequestSchemaCurrency value) {
        this.currency = value;
    }
    /**
     * Sets the owner property value. An owner is the tenant a subscription, cart, receipt, or usage record belongs to. Usually a team, organization, or workspace ID, or the user ID for single-user products.
     * @param value Value to set for the owner property.
     */
    public void setOwner(@jakarta.annotation.Nullable final String value) {
        this.owner = value;
    }
    /**
     * Composed type wrapper for classes {@link String}, {@link UpdateCartRequestSchemaCurrencyMember1}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class UpdateCartRequestSchemaCurrency implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Composed type representation for type {@link UpdateCartRequestSchemaCurrencyMember1}
         */
        private UpdateCartRequestSchemaCurrencyMember1 updateCartRequestSchemaCurrencyMember1;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link UpdateCartRequestSchemaCurrency}
         */
        @jakarta.annotation.Nonnull
        public static UpdateCartRequestSchemaCurrency createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final UpdateCartRequestSchemaCurrency result = new UpdateCartRequestSchemaCurrency();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setUpdateCartRequestSchemaCurrencyMember1(new UpdateCartRequestSchemaCurrencyMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getUpdateCartRequestSchemaCurrencyMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getUpdateCartRequestSchemaCurrencyMember1());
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
         * Gets the UpdateCartRequestSchema_currencyMember1 property value. Composed type representation for type {@link UpdateCartRequestSchemaCurrencyMember1}
         * @return a {@link UpdateCartRequestSchemaCurrencyMember1}
         */
        @jakarta.annotation.Nullable
        public UpdateCartRequestSchemaCurrencyMember1 getUpdateCartRequestSchemaCurrencyMember1() {
            return this.updateCartRequestSchemaCurrencyMember1;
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
                writer.writeObjectValue(null, this.getUpdateCartRequestSchemaCurrencyMember1());
            }
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
        /**
         * Sets the UpdateCartRequestSchema_currencyMember1 property value. Composed type representation for type {@link UpdateCartRequestSchemaCurrencyMember1}
         * @param value Value to set for the UpdateCartRequestSchema_currencyMember1 property.
         */
        public void setUpdateCartRequestSchemaCurrencyMember1(@jakarta.annotation.Nullable final UpdateCartRequestSchemaCurrencyMember1 value) {
            this.updateCartRequestSchemaCurrencyMember1 = value;
        }
    }
}
