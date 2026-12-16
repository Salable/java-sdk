package com.salable.sdk.client.models;

import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class GetPlanListSchema implements Parsable {
    /**
     * The data property
     */
    private java.util.List<GetPlanListSchemaData> data;
    /**
     * The filterOptions property
     */
    private FilterOptions filterOptions;
    /**
     * The hasMore property
     */
    private Boolean hasMore;
    /**
     * The nextCursor property
     */
    private String nextCursor;
    /**
     * The previousCursor property
     */
    private String previousCursor;
    /**
     * The type property
     */
    private String type;
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link GetPlanListSchema}
     */
    @jakarta.annotation.Nonnull
    public static GetPlanListSchema createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new GetPlanListSchema();
    }
    /**
     * Gets the data property value. The data property
     * @return a {@link java.util.List<GetPlanListSchemaData>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<GetPlanListSchemaData> getData() {
        return this.data;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("data", (n) -> { this.setData(n.getCollectionOfObjectValues(GetPlanListSchemaData::createFromDiscriminatorValue)); });
        deserializerMap.put("filterOptions", (n) -> { this.setFilterOptions(n.getObjectValue(FilterOptions::createFromDiscriminatorValue)); });
        deserializerMap.put("hasMore", (n) -> { this.setHasMore(n.getBooleanValue()); });
        deserializerMap.put("nextCursor", (n) -> { this.setNextCursor(n.getStringValue()); });
        deserializerMap.put("previousCursor", (n) -> { this.setPreviousCursor(n.getStringValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the filterOptions property value. The filterOptions property
     * @return a {@link FilterOptions}
     */
    @jakarta.annotation.Nullable
    public FilterOptions getFilterOptions() {
        return this.filterOptions;
    }
    /**
     * Gets the hasMore property value. The hasMore property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getHasMore() {
        return this.hasMore;
    }
    /**
     * Gets the nextCursor property value. The nextCursor property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNextCursor() {
        return this.nextCursor;
    }
    /**
     * Gets the previousCursor property value. The previousCursor property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPreviousCursor() {
        return this.previousCursor;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getType() {
        return this.type;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("data", this.getData());
        writer.writeObjectValue("filterOptions", this.getFilterOptions());
        writer.writeBooleanValue("hasMore", this.getHasMore());
        writer.writeStringValue("nextCursor", this.getNextCursor());
        writer.writeStringValue("previousCursor", this.getPreviousCursor());
        writer.writeStringValue("type", this.getType());
    }
    /**
     * Sets the data property value. The data property
     * @param value Value to set for the data property.
     */
    public void setData(@jakarta.annotation.Nullable final java.util.List<GetPlanListSchemaData> value) {
        this.data = value;
    }
    /**
     * Sets the filterOptions property value. The filterOptions property
     * @param value Value to set for the filterOptions property.
     */
    public void setFilterOptions(@jakarta.annotation.Nullable final FilterOptions value) {
        this.filterOptions = value;
    }
    /**
     * Sets the hasMore property value. The hasMore property
     * @param value Value to set for the hasMore property.
     */
    public void setHasMore(@jakarta.annotation.Nullable final Boolean value) {
        this.hasMore = value;
    }
    /**
     * Sets the nextCursor property value. The nextCursor property
     * @param value Value to set for the nextCursor property.
     */
    public void setNextCursor(@jakarta.annotation.Nullable final String value) {
        this.nextCursor = value;
    }
    /**
     * Sets the previousCursor property value. The previousCursor property
     * @param value Value to set for the previousCursor property.
     */
    public void setPreviousCursor(@jakarta.annotation.Nullable final String value) {
        this.previousCursor = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
}
