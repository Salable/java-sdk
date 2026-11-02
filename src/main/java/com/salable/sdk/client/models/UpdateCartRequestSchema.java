package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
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
     * The owner property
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
        deserializerMap.put("currency", (n) -> { this.setCurrency(n.getEnumValue(UpdateCartRequestSchemaCurrency::forValue)); });
        deserializerMap.put("owner", (n) -> { this.setOwner(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the owner property value. The owner property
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
        writer.writeEnumValue("currency", this.getCurrency());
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
     * Sets the owner property value. The owner property
     * @param value Value to set for the owner property.
     */
    public void setOwner(@jakarta.annotation.Nullable final String value) {
        this.owner = value;
    }
}
