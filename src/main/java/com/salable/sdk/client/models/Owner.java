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
public class Owner implements Parsable {
    /**
     * The createdAt property
     */
    private String createdAt;
    /**
     * The emailAddress property
     */
    private OwnerEmailAddress emailAddress;
    /**
     * The id property
     */
    private String id;
    /**
     * The organisation property
     */
    private String organisation;
    /**
     * The stripeCustomerId property
     */
    private OwnerStripeCustomerId stripeCustomerId;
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
     * @return a {@link Owner}
     */
    @jakarta.annotation.Nonnull
    public static Owner createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new Owner();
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
     * @return a {@link OwnerEmailAddress}
     */
    @jakarta.annotation.Nullable
    public OwnerEmailAddress getEmailAddress() {
        return this.emailAddress;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("createdAt", (n) -> { this.setCreatedAt(n.getStringValue()); });
        deserializerMap.put("emailAddress", (n) -> { this.setEmailAddress(n.getObjectValue(OwnerEmailAddress::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("organisation", (n) -> { this.setOrganisation(n.getStringValue()); });
        deserializerMap.put("stripeCustomerId", (n) -> { this.setStripeCustomerId(n.getObjectValue(OwnerStripeCustomerId::createFromDiscriminatorValue)); });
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
     * Gets the stripeCustomerId property value. The stripeCustomerId property
     * @return a {@link OwnerStripeCustomerId}
     */
    @jakarta.annotation.Nullable
    public OwnerStripeCustomerId getStripeCustomerId() {
        return this.stripeCustomerId;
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
        writer.writeObjectValue("emailAddress", this.getEmailAddress());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("organisation", this.getOrganisation());
        writer.writeObjectValue("stripeCustomerId", this.getStripeCustomerId());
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
    public void setEmailAddress(@jakarta.annotation.Nullable final OwnerEmailAddress value) {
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
     * Sets the stripeCustomerId property value. The stripeCustomerId property
     * @param value Value to set for the stripeCustomerId property.
     */
    public void setStripeCustomerId(@jakarta.annotation.Nullable final OwnerStripeCustomerId value) {
        this.stripeCustomerId = value;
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
    /**
     * Composed type wrapper for classes {@link OwnerEmailAddressMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OwnerEmailAddress implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OwnerEmailAddressMember1}
         */
        private OwnerEmailAddressMember1 ownerEmailAddressMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OwnerEmailAddress}
         */
        @jakarta.annotation.Nonnull
        public static OwnerEmailAddress createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OwnerEmailAddress result = new OwnerEmailAddress();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOwnerEmailAddressMember1(new OwnerEmailAddressMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOwnerEmailAddressMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOwnerEmailAddressMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the Owner_emailAddressMember1 property value. Composed type representation for type {@link OwnerEmailAddressMember1}
         * @return a {@link OwnerEmailAddressMember1}
         */
        @jakarta.annotation.Nullable
        public OwnerEmailAddressMember1 getOwnerEmailAddressMember1() {
            return this.ownerEmailAddressMember1;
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
                writer.writeObjectValue(null, this.getOwnerEmailAddressMember1());
            }
        }
        /**
         * Sets the Owner_emailAddressMember1 property value. Composed type representation for type {@link OwnerEmailAddressMember1}
         * @param value Value to set for the Owner_emailAddressMember1 property.
         */
        public void setOwnerEmailAddressMember1(@jakarta.annotation.Nullable final OwnerEmailAddressMember1 value) {
            this.ownerEmailAddressMember1 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
    /**
     * Composed type wrapper for classes {@link OwnerStripeCustomerIdMember1}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class OwnerStripeCustomerId implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link OwnerStripeCustomerIdMember1}
         */
        private OwnerStripeCustomerIdMember1 ownerStripeCustomerIdMember1;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link OwnerStripeCustomerId}
         */
        @jakarta.annotation.Nonnull
        public static OwnerStripeCustomerId createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final OwnerStripeCustomerId result = new OwnerStripeCustomerId();
            if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            } else {
                result.setOwnerStripeCustomerIdMember1(new OwnerStripeCustomerIdMember1());
            }
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getOwnerStripeCustomerIdMember1() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getOwnerStripeCustomerIdMember1());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the Owner_stripeCustomerIdMember1 property value. Composed type representation for type {@link OwnerStripeCustomerIdMember1}
         * @return a {@link OwnerStripeCustomerIdMember1}
         */
        @jakarta.annotation.Nullable
        public OwnerStripeCustomerIdMember1 getOwnerStripeCustomerIdMember1() {
            return this.ownerStripeCustomerIdMember1;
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
                writer.writeObjectValue(null, this.getOwnerStripeCustomerIdMember1());
            }
        }
        /**
         * Sets the Owner_stripeCustomerIdMember1 property value. Composed type representation for type {@link OwnerStripeCustomerIdMember1}
         * @param value Value to set for the Owner_stripeCustomerIdMember1 property.
         */
        public void setOwnerStripeCustomerIdMember1(@jakarta.annotation.Nullable final OwnerStripeCustomerIdMember1 value) {
            this.ownerStripeCustomerIdMember1 = value;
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
