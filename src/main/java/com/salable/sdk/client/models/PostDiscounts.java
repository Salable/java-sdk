package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PostDiscounts implements Parsable {
    /**
     * The Stripe coupon ID to apply to the checkout session.
     */
    private String coupon;
    /**
     * The Stripe promotion code ID to apply to the checkout session.
     */
    private String promotionCode;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PostDiscounts}
     */
    @jakarta.annotation.Nonnull
    public static PostDiscounts createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PostDiscounts();
    }
    /**
     * Gets the coupon property value. The Stripe coupon ID to apply to the checkout session.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCoupon() {
        return this.coupon;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("coupon", (n) -> { this.setCoupon(n.getStringValue()); });
        deserializerMap.put("promotionCode", (n) -> { this.setPromotionCode(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the promotionCode property value. The Stripe promotion code ID to apply to the checkout session.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPromotionCode() {
        return this.promotionCode;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("coupon", this.getCoupon());
        writer.writeStringValue("promotionCode", this.getPromotionCode());
    }
    /**
     * Sets the coupon property value. The Stripe coupon ID to apply to the checkout session.
     * @param value Value to set for the coupon property.
     */
    public void setCoupon(@jakarta.annotation.Nullable final String value) {
        this.coupon = value;
    }
    /**
     * Sets the promotionCode property value. The Stripe promotion code ID to apply to the checkout session.
     * @param value Value to set for the promotionCode property.
     */
    public void setPromotionCode(@jakarta.annotation.Nullable final String value) {
        this.promotionCode = value;
    }
}
