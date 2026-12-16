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
public class PaymentMethodOptions implements AdditionalDataHolder, Parsable {
    /**
     * The acss_debit property
     */
    private UntypedNode acssDebit;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The bancontact property
     */
    private UntypedNode bancontact;
    /**
     * The card property
     */
    private Card card;
    /**
     * The customer_balance property
     */
    private UntypedNode customerBalance;
    /**
     * The konbini property
     */
    private UntypedNode konbini;
    /**
     * The sepa_debit property
     */
    private UntypedNode sepaDebit;
    /**
     * The us_bank_account property
     */
    private UntypedNode usBankAccount;
    /**
     * Instantiates a new {@link PaymentMethodOptions} and sets the default values.
     */
    public PaymentMethodOptions() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PaymentMethodOptions}
     */
    @jakarta.annotation.Nonnull
    public static PaymentMethodOptions createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PaymentMethodOptions();
    }
    /**
     * Gets the acss_debit property value. The acss_debit property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getAcssDebit() {
        return this.acssDebit;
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
     * Gets the bancontact property value. The bancontact property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getBancontact() {
        return this.bancontact;
    }
    /**
     * Gets the card property value. The card property
     * @return a {@link Card}
     */
    @jakarta.annotation.Nullable
    public Card getCard() {
        return this.card;
    }
    /**
     * Gets the customer_balance property value. The customer_balance property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getCustomerBalance() {
        return this.customerBalance;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("acss_debit", (n) -> { this.setAcssDebit(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("bancontact", (n) -> { this.setBancontact(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("card", (n) -> { this.setCard(n.getObjectValue(Card::createFromDiscriminatorValue)); });
        deserializerMap.put("customer_balance", (n) -> { this.setCustomerBalance(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("konbini", (n) -> { this.setKonbini(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("sepa_debit", (n) -> { this.setSepaDebit(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        deserializerMap.put("us_bank_account", (n) -> { this.setUsBankAccount(n.getObjectValue(UntypedNode::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the konbini property value. The konbini property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getKonbini() {
        return this.konbini;
    }
    /**
     * Gets the sepa_debit property value. The sepa_debit property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getSepaDebit() {
        return this.sepaDebit;
    }
    /**
     * Gets the us_bank_account property value. The us_bank_account property
     * @return a {@link UntypedNode}
     */
    @jakarta.annotation.Nullable
    public UntypedNode getUsBankAccount() {
        return this.usBankAccount;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("acss_debit", this.getAcssDebit());
        writer.writeObjectValue("bancontact", this.getBancontact());
        writer.writeObjectValue("card", this.getCard());
        writer.writeObjectValue("customer_balance", this.getCustomerBalance());
        writer.writeObjectValue("konbini", this.getKonbini());
        writer.writeObjectValue("sepa_debit", this.getSepaDebit());
        writer.writeObjectValue("us_bank_account", this.getUsBankAccount());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the acss_debit property value. The acss_debit property
     * @param value Value to set for the acss_debit property.
     */
    public void setAcssDebit(@jakarta.annotation.Nullable final UntypedNode value) {
        this.acssDebit = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the bancontact property value. The bancontact property
     * @param value Value to set for the bancontact property.
     */
    public void setBancontact(@jakarta.annotation.Nullable final UntypedNode value) {
        this.bancontact = value;
    }
    /**
     * Sets the card property value. The card property
     * @param value Value to set for the card property.
     */
    public void setCard(@jakarta.annotation.Nullable final Card value) {
        this.card = value;
    }
    /**
     * Sets the customer_balance property value. The customer_balance property
     * @param value Value to set for the customer_balance property.
     */
    public void setCustomerBalance(@jakarta.annotation.Nullable final UntypedNode value) {
        this.customerBalance = value;
    }
    /**
     * Sets the konbini property value. The konbini property
     * @param value Value to set for the konbini property.
     */
    public void setKonbini(@jakarta.annotation.Nullable final UntypedNode value) {
        this.konbini = value;
    }
    /**
     * Sets the sepa_debit property value. The sepa_debit property
     * @param value Value to set for the sepa_debit property.
     */
    public void setSepaDebit(@jakarta.annotation.Nullable final UntypedNode value) {
        this.sepaDebit = value;
    }
    /**
     * Sets the us_bank_account property value. The us_bank_account property
     * @param value Value to set for the us_bank_account property.
     */
    public void setUsBankAccount(@jakarta.annotation.Nullable final UntypedNode value) {
        this.usBankAccount = value;
    }
}
