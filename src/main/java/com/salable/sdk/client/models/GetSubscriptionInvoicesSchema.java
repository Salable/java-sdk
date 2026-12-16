package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class GetSubscriptionInvoicesSchema implements Parsable {
    /**
     * The data property
     */
    private java.util.List<GetSubscriptionInvoicesSchemaData> data;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link GetSubscriptionInvoicesSchema}
     */
    @jakarta.annotation.Nonnull
    public static GetSubscriptionInvoicesSchema createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new GetSubscriptionInvoicesSchema();
    }
    /**
     * Gets the data property value. The data property
     * @return a {@link java.util.List<GetSubscriptionInvoicesSchemaData>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<GetSubscriptionInvoicesSchemaData> getData() {
        return this.data;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(1);
        deserializerMap.put("data", (n) -> { this.setData(n.getCollectionOfObjectValues(GetSubscriptionInvoicesSchemaData::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("data", this.getData());
    }
    /**
     * Sets the data property value. The data property
     * @param value Value to set for the data property.
     */
    public void setData(@jakarta.annotation.Nullable final java.util.List<GetSubscriptionInvoicesSchemaData> value) {
        this.data = value;
    }
}
