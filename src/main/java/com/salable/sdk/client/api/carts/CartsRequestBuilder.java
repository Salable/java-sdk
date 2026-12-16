package com.salable.sdk.client.api.carts;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.QueryParameters;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import com.salable.sdk.client.api.carts.batch.BatchRequestBuilder;
import com.salable.sdk.client.api.carts.item.CartsItemRequestBuilder;
import com.salable.sdk.client.models.CreateCartRequestSchema;
import com.salable.sdk.client.models.CreateCartResponseSchema;
import com.salable.sdk.client.models.ErrorResponseBody;
import com.salable.sdk.client.models.GetCartListSchema;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /api/carts
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CartsRequestBuilder extends BaseRequestBuilder {
    /**
     * The batch property
     * @return a {@link BatchRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public BatchRequestBuilder batch() {
        return new BatchRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the com.salable.sdk.client.api.carts.item collection
     * @param id Resource ID
     * @return a {@link CartsItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CartsItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new CartsItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link CartsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CartsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/api/carts{?after*,before*,expand,limit*,owner,ownerId,search*,status}", pathParameters);
    }
    /**
     * Instantiates a new {@link CartsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CartsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/api/carts{?after*,before*,expand,limit*,owner,ownerId,search*,status}", rawUrl);
    }
    /**
     * Returns a list of active carts in reverse chronological order by creation date.
     * @return a {@link GetCartListSchema}
     * @throws ErrorResponseBody When receiving a 400 status code
     * @throws ErrorResponseBody When receiving a 401 status code
     * @throws ErrorResponseBody When receiving a 403 status code
     * @throws ErrorResponseBody When receiving a 404 status code
     * @throws ErrorResponseBody When receiving a 405 status code
     * @throws ErrorResponseBody When receiving a 429 status code
     * @throws ErrorResponseBody When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public GetCartListSchema get() {
        return get(null);
    }
    /**
     * Returns a list of active carts in reverse chronological order by creation date.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link GetCartListSchema}
     * @throws ErrorResponseBody When receiving a 400 status code
     * @throws ErrorResponseBody When receiving a 401 status code
     * @throws ErrorResponseBody When receiving a 403 status code
     * @throws ErrorResponseBody When receiving a 404 status code
     * @throws ErrorResponseBody When receiving a 405 status code
     * @throws ErrorResponseBody When receiving a 429 status code
     * @throws ErrorResponseBody When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public GetCartListSchema get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("401", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("403", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("404", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("405", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("429", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("500", ErrorResponseBody::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, GetCartListSchema::createFromDiscriminatorValue);
    }
    /**
     * Creates a new Cart for the specified owner. A Cart supports multi-Plan purchases on a single Subscription which enables plugin and add-on pricing models. Carts may also be created without a grantee, this allows customer to assemble a purchase before signing up; the Cart can then be attached to their account at sign-in.
     * @param body The request body
     * @return a {@link CreateCartResponseSchema}
     * @throws ErrorResponseBody When receiving a 400 status code
     * @throws ErrorResponseBody When receiving a 401 status code
     * @throws ErrorResponseBody When receiving a 403 status code
     * @throws ErrorResponseBody When receiving a 404 status code
     * @throws ErrorResponseBody When receiving a 405 status code
     * @throws ErrorResponseBody When receiving a 429 status code
     * @throws ErrorResponseBody When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public CreateCartResponseSchema post(@jakarta.annotation.Nonnull final CreateCartRequestSchema body) {
        return post(body, null);
    }
    /**
     * Creates a new Cart for the specified owner. A Cart supports multi-Plan purchases on a single Subscription which enables plugin and add-on pricing models. Carts may also be created without a grantee, this allows customer to assemble a purchase before signing up; the Cart can then be attached to their account at sign-in.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link CreateCartResponseSchema}
     * @throws ErrorResponseBody When receiving a 400 status code
     * @throws ErrorResponseBody When receiving a 401 status code
     * @throws ErrorResponseBody When receiving a 403 status code
     * @throws ErrorResponseBody When receiving a 404 status code
     * @throws ErrorResponseBody When receiving a 405 status code
     * @throws ErrorResponseBody When receiving a 429 status code
     * @throws ErrorResponseBody When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public CreateCartResponseSchema post(@jakarta.annotation.Nonnull final CreateCartRequestSchema body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, CreateCartResponseSchema::createFromDiscriminatorValue);
    }
    /**
     * Returns a list of active carts in reverse chronological order by creation date.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * Returns a list of active carts in reverse chronological order by creation date.
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.GET, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, GetRequestConfiguration::new, x -> x.queryParameters);
        requestInfo.headers.tryAdd("Accept", "application/json");
        return requestInfo;
    }
    /**
     * Creates a new Cart for the specified owner. A Cart supports multi-Plan purchases on a single Subscription which enables plugin and add-on pricing models. Carts may also be created without a grantee, this allows customer to assemble a purchase before signing up; the Cart can then be attached to their account at sign-in.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final CreateCartRequestSchema body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Creates a new Cart for the specified owner. A Cart supports multi-Plan purchases on a single Subscription which enables plugin and add-on pricing models. Carts may also be created without a grantee, this allows customer to assemble a purchase before signing up; the Cart can then be attached to their account at sign-in.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final CreateCartRequestSchema body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = new RequestInformation(HttpMethod.POST, urlTemplate, pathParameters);
        requestInfo.configure(requestConfiguration, PostRequestConfiguration::new);
        requestInfo.headers.tryAdd("Accept", "application/json");
        requestInfo.setContentFromParsable(requestAdapter, "application/json", body);
        return requestInfo;
    }
    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link CartsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CartsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new CartsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Returns a list of active carts in reverse chronological order by creation date.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        /**
         * Return records after this cursor for forward pagination. Use the `nextCursor` from a previous response.
         */
        @jakarta.annotation.Nullable
        public String after;
        /**
         * Return records before this cursor for backwards pagination. Use the `previousCursor` from a previous response.
         */
        @jakarta.annotation.Nullable
        public String before;
        /**
         * Expand related resources inline. Accepts a comma-separated list. Supported values: `owner`.
         */
        @jakarta.annotation.Nonnull
        public GetExpandQueryParameterType[] expand;
        /**
         * The number of records returned in a response. Value between 1 and 100. Defaults to 25.
         */
        @jakarta.annotation.Nullable
        public Integer limit;
        /**
         * Filter by owner ID. Accepts a comma-separated list of owner IDs.
         */
        @jakarta.annotation.Nullable
        public String[] owner;
        /**
         * Deprecated: use `owner` instead.
         * @deprecated
         * 
         */
        @Deprecated
        @jakarta.annotation.Nullable
        public String[] ownerId;
        /**
         * Search carts by ID.
         */
        @jakarta.annotation.Nullable
        public String search;
        /**
         * Filter by cart status. Accepts a comma-separated list. One of `active`, `abandoned`, `complete`.
         */
        @jakarta.annotation.Nonnull
        public GetStatusQueryParameterType[] status;
        /**
         * Extracts the query parameters into a map for the URI template parsing.
         * @return a {@link Map<String, Object>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, Object> toQueryParameters() {
            final Map<String, Object> allQueryParams = new HashMap();
            allQueryParams.put("after", after);
            allQueryParams.put("before", before);
            allQueryParams.put("limit", limit);
            allQueryParams.put("search", search);
            allQueryParams.put("expand", expand);
            allQueryParams.put("status", status);
            allQueryParams.put("owner", owner);
            allQueryParams.put("ownerId", ownerId);
            return allQueryParams;
        }
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetRequestConfiguration extends BaseRequestConfiguration {
        /**
         * Request query parameters
         */
        @jakarta.annotation.Nullable
        public GetQueryParameters queryParameters = new GetQueryParameters();
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
