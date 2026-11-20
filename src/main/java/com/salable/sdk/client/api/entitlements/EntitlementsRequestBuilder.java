package com.salable.sdk.client.api.entitlements;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.QueryParameters;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import com.salable.sdk.client.api.entitlements.check.CheckRequestBuilder;
import com.salable.sdk.client.api.entitlements.item.EntitlementsItemRequestBuilder;
import com.salable.sdk.client.models.CreateEntitlementRequestSchema;
import com.salable.sdk.client.models.CreateEntitlementResponseSchema;
import com.salable.sdk.client.models.ErrorResponseBody;
import com.salable.sdk.client.models.GetEntitlementsListSchema;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /api/entitlements
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EntitlementsRequestBuilder extends BaseRequestBuilder {
    /**
     * The check property
     * @return a {@link CheckRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CheckRequestBuilder check() {
        return new CheckRequestBuilder(pathParameters, requestAdapter);
    }
    /**
     * Gets an item from the com.salable.sdk.client.api.entitlements.item collection
     * @param id Resource ID
     * @return a {@link EntitlementsItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EntitlementsItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new EntitlementsItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link EntitlementsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public EntitlementsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/api/entitlements{?after*,before*,limit*,plan*,planId*,search*}", pathParameters);
    }
    /**
     * Instantiates a new {@link EntitlementsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public EntitlementsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/api/entitlements{?after*,before*,limit*,plan*,planId*,search*}", rawUrl);
    }
    /**
     * List Entitlements
     * @return a {@link GetEntitlementsListSchema}
     * @throws ErrorResponseBody When receiving a 400 status code
     * @throws ErrorResponseBody When receiving a 401 status code
     * @throws ErrorResponseBody When receiving a 403 status code
     * @throws ErrorResponseBody When receiving a 404 status code
     * @throws ErrorResponseBody When receiving a 405 status code
     * @throws ErrorResponseBody When receiving a 429 status code
     * @throws ErrorResponseBody When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public GetEntitlementsListSchema get() {
        return get(null);
    }
    /**
     * List Entitlements
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link GetEntitlementsListSchema}
     * @throws ErrorResponseBody When receiving a 400 status code
     * @throws ErrorResponseBody When receiving a 401 status code
     * @throws ErrorResponseBody When receiving a 403 status code
     * @throws ErrorResponseBody When receiving a 404 status code
     * @throws ErrorResponseBody When receiving a 405 status code
     * @throws ErrorResponseBody When receiving a 429 status code
     * @throws ErrorResponseBody When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public GetEntitlementsListSchema get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("401", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("403", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("404", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("405", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("429", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("500", ErrorResponseBody::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, GetEntitlementsListSchema::createFromDiscriminatorValue);
    }
    /**
     * Create Entitlement
     * @param body The request body
     * @return a {@link CreateEntitlementResponseSchema}
     * @throws ErrorResponseBody When receiving a 400 status code
     * @throws ErrorResponseBody When receiving a 401 status code
     * @throws ErrorResponseBody When receiving a 403 status code
     * @throws ErrorResponseBody When receiving a 404 status code
     * @throws ErrorResponseBody When receiving a 405 status code
     * @throws ErrorResponseBody When receiving a 429 status code
     * @throws ErrorResponseBody When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public CreateEntitlementResponseSchema post(@jakarta.annotation.Nonnull final CreateEntitlementRequestSchema body) {
        return post(body, null);
    }
    /**
     * Create Entitlement
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link CreateEntitlementResponseSchema}
     * @throws ErrorResponseBody When receiving a 400 status code
     * @throws ErrorResponseBody When receiving a 401 status code
     * @throws ErrorResponseBody When receiving a 403 status code
     * @throws ErrorResponseBody When receiving a 404 status code
     * @throws ErrorResponseBody When receiving a 405 status code
     * @throws ErrorResponseBody When receiving a 429 status code
     * @throws ErrorResponseBody When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public CreateEntitlementResponseSchema post(@jakarta.annotation.Nonnull final CreateEntitlementRequestSchema body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, CreateEntitlementResponseSchema::createFromDiscriminatorValue);
    }
    /**
     * List Entitlements
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * List Entitlements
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
     * Create Entitlement
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final CreateEntitlementRequestSchema body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Create Entitlement
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final CreateEntitlementRequestSchema body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link EntitlementsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public EntitlementsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new EntitlementsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * List Entitlements
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String after;
        @jakarta.annotation.Nullable
        public String before;
        /**
         * The number of records returned in a response. Value between 1 and 100. Defaults to 25.
         */
        @jakarta.annotation.Nullable
        public Integer limit;
        /**
         * Returns only entitlements linked to this plan ID.
         */
        @jakarta.annotation.Nullable
        public String plan;
        /**
         * Deprecated: use `plan` instead.
         * @deprecated
         * 
         */
        @Deprecated
        @jakarta.annotation.Nullable
        public String planId;
        @jakarta.annotation.Nullable
        public String search;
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
            allQueryParams.put("plan", plan);
            allQueryParams.put("planId", planId);
            allQueryParams.put("search", search);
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
