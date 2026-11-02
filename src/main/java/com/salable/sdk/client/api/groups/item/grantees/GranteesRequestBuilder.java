package com.salable.sdk.client.api.groups.item.grantees;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.ParseNodeHelper;
import com.microsoft.kiota.serialization.SerializationWriter;
import com.salable.sdk.client.models.ErrorResponseBody;
import com.salable.sdk.client.models.ManageGranteesRequestSchemaAdd;
import com.salable.sdk.client.models.ManageGranteesRequestSchemaRemove;
import com.salable.sdk.client.models.ManageGranteesRequestSchemaReplace;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /api/groups/{id}/grantees
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class GranteesRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link GranteesRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public GranteesRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/api/groups/{id}/grantees", pathParameters);
    }
    /**
     * Instantiates a new {@link GranteesRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public GranteesRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/api/groups/{id}/grantees", rawUrl);
    }
    /**
     * Add, remove, or replace grantees in a grantee group.
     * @param body The request body
     * @throws ErrorResponseBody When receiving a 400 status code
     * @throws ErrorResponseBody When receiving a 401 status code
     * @throws ErrorResponseBody When receiving a 403 status code
     * @throws ErrorResponseBody When receiving a 404 status code
     * @throws ErrorResponseBody When receiving a 405 status code
     * @throws ErrorResponseBody When receiving a 429 status code
     * @throws ErrorResponseBody When receiving a 500 status code
     */
    public void post(@jakarta.annotation.Nonnull final java.util.List<ManageGranteesRequestSchema> body) {
        post(body, null);
    }
    /**
     * Add, remove, or replace grantees in a grantee group.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @throws ErrorResponseBody When receiving a 400 status code
     * @throws ErrorResponseBody When receiving a 401 status code
     * @throws ErrorResponseBody When receiving a 403 status code
     * @throws ErrorResponseBody When receiving a 404 status code
     * @throws ErrorResponseBody When receiving a 405 status code
     * @throws ErrorResponseBody When receiving a 429 status code
     * @throws ErrorResponseBody When receiving a 500 status code
     */
    public void post(@jakarta.annotation.Nonnull final java.util.List<ManageGranteesRequestSchema> body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("401", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("403", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("404", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("405", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("429", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("500", ErrorResponseBody::createFromDiscriminatorValue);
        this.requestAdapter.sendPrimitive(requestInfo, errorMapping, Void.class);
    }
    /**
     * Add, remove, or replace grantees in a grantee group.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final java.util.List<ManageGranteesRequestSchema> body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Add, remove, or replace grantees in a grantee group.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final java.util.List<ManageGranteesRequestSchema> body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.POST, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, PostRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        requestInfo.setContentFromParsable(requestAdapter, "application/json", body.toArray(new ManageGranteesRequestSchema[0]));
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link GranteesRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public GranteesRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new GranteesRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Composed type wrapper for classes {@link ManageGranteesRequestSchemaAdd}, {@link ManageGranteesRequestSchemaRemove}, {@link ManageGranteesRequestSchemaReplace}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ManageGranteesRequestSchema implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link ManageGranteesRequestSchemaAdd}
         */
        private ManageGranteesRequestSchemaAdd manageGranteesRequestSchemaAdd;
        /**
         * Composed type representation for type {@link ManageGranteesRequestSchemaRemove}
         */
        private ManageGranteesRequestSchemaRemove manageGranteesRequestSchemaRemove;
        /**
         * Composed type representation for type {@link ManageGranteesRequestSchemaReplace}
         */
        private ManageGranteesRequestSchemaReplace manageGranteesRequestSchemaReplace;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ManageGranteesRequestSchema}
         */
        @jakarta.annotation.Nonnull
        public static ManageGranteesRequestSchema createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ManageGranteesRequestSchema result = new ManageGranteesRequestSchema();
            result.setManageGranteesRequestSchemaAdd(new ManageGranteesRequestSchemaAdd());
            result.setManageGranteesRequestSchemaRemove(new ManageGranteesRequestSchemaRemove());
            result.setManageGranteesRequestSchemaReplace(new ManageGranteesRequestSchemaReplace());
            return result;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getManageGranteesRequestSchemaAdd() != null || this.getManageGranteesRequestSchemaRemove() != null || this.getManageGranteesRequestSchemaReplace() != null) {
                return ParseNodeHelper.mergeDeserializersForIntersectionWrapper(this.getManageGranteesRequestSchemaAdd(), this.getManageGranteesRequestSchemaRemove(), this.getManageGranteesRequestSchemaReplace());
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the ManageGranteesRequestSchemaAdd property value. Composed type representation for type {@link ManageGranteesRequestSchemaAdd}
         * @return a {@link ManageGranteesRequestSchemaAdd}
         */
        @jakarta.annotation.Nullable
        public ManageGranteesRequestSchemaAdd getManageGranteesRequestSchemaAdd() {
            return this.manageGranteesRequestSchemaAdd;
        }
        /**
         * Gets the ManageGranteesRequestSchemaRemove property value. Composed type representation for type {@link ManageGranteesRequestSchemaRemove}
         * @return a {@link ManageGranteesRequestSchemaRemove}
         */
        @jakarta.annotation.Nullable
        public ManageGranteesRequestSchemaRemove getManageGranteesRequestSchemaRemove() {
            return this.manageGranteesRequestSchemaRemove;
        }
        /**
         * Gets the ManageGranteesRequestSchemaReplace property value. Composed type representation for type {@link ManageGranteesRequestSchemaReplace}
         * @return a {@link ManageGranteesRequestSchemaReplace}
         */
        @jakarta.annotation.Nullable
        public ManageGranteesRequestSchemaReplace getManageGranteesRequestSchemaReplace() {
            return this.manageGranteesRequestSchemaReplace;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            writer.writeObjectValue(null, this.getManageGranteesRequestSchemaAdd(), this.getManageGranteesRequestSchemaRemove(), this.getManageGranteesRequestSchemaReplace());
        }
        /**
         * Sets the ManageGranteesRequestSchemaAdd property value. Composed type representation for type {@link ManageGranteesRequestSchemaAdd}
         * @param value Value to set for the ManageGranteesRequestSchemaAdd property.
         */
        public void setManageGranteesRequestSchemaAdd(@jakarta.annotation.Nullable final ManageGranteesRequestSchemaAdd value) {
            this.manageGranteesRequestSchemaAdd = value;
        }
        /**
         * Sets the ManageGranteesRequestSchemaRemove property value. Composed type representation for type {@link ManageGranteesRequestSchemaRemove}
         * @param value Value to set for the ManageGranteesRequestSchemaRemove property.
         */
        public void setManageGranteesRequestSchemaRemove(@jakarta.annotation.Nullable final ManageGranteesRequestSchemaRemove value) {
            this.manageGranteesRequestSchemaRemove = value;
        }
        /**
         * Sets the ManageGranteesRequestSchemaReplace property value. Composed type representation for type {@link ManageGranteesRequestSchemaReplace}
         * @param value Value to set for the ManageGranteesRequestSchemaReplace property.
         */
        public void setManageGranteesRequestSchemaReplace(@jakarta.annotation.Nullable final ManageGranteesRequestSchemaReplace value) {
            this.manageGranteesRequestSchemaReplace = value;
        }
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
