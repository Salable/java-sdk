package com.salable.sdk.client.api.groups;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.QueryParameters;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import com.salable.sdk.client.api.groups.item.GroupsItemRequestBuilder;
import com.salable.sdk.client.models.CreateGroupRequestSchema;
import com.salable.sdk.client.models.CreateGroupResponseSchema;
import com.salable.sdk.client.models.ErrorResponseBody;
import com.salable.sdk.client.models.GetGroupsListSchema;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /api/groups
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class GroupsRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the com.salable.sdk.client.api.groups.item collection
     * @param id Resource ID
     * @return a {@link GroupsItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public GroupsItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new GroupsItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link GroupsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public GroupsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/api/groups{?after*,before*,expand,limit*,owner*,search*}", pathParameters);
    }
    /**
     * Instantiates a new {@link GroupsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public GroupsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/api/groups{?after*,before*,expand,limit*,owner*,search*}", rawUrl);
    }
    /**
     * List Groups
     * @return a {@link GetGroupsListSchema}
     * @throws ErrorResponseBody When receiving a 400 status code
     * @throws ErrorResponseBody When receiving a 401 status code
     * @throws ErrorResponseBody When receiving a 403 status code
     * @throws ErrorResponseBody When receiving a 404 status code
     * @throws ErrorResponseBody When receiving a 405 status code
     * @throws ErrorResponseBody When receiving a 429 status code
     * @throws ErrorResponseBody When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public GetGroupsListSchema get() {
        return get(null);
    }
    /**
     * List Groups
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link GetGroupsListSchema}
     * @throws ErrorResponseBody When receiving a 400 status code
     * @throws ErrorResponseBody When receiving a 401 status code
     * @throws ErrorResponseBody When receiving a 403 status code
     * @throws ErrorResponseBody When receiving a 404 status code
     * @throws ErrorResponseBody When receiving a 405 status code
     * @throws ErrorResponseBody When receiving a 429 status code
     * @throws ErrorResponseBody When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public GetGroupsListSchema get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("401", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("403", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("404", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("405", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("429", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("500", ErrorResponseBody::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, GetGroupsListSchema::createFromDiscriminatorValue);
    }
    /**
     * Create a new group
     * @param body The request body
     * @return a {@link CreateGroupResponseSchema}
     * @throws ErrorResponseBody When receiving a 400 status code
     * @throws ErrorResponseBody When receiving a 401 status code
     * @throws ErrorResponseBody When receiving a 403 status code
     * @throws ErrorResponseBody When receiving a 404 status code
     * @throws ErrorResponseBody When receiving a 405 status code
     * @throws ErrorResponseBody When receiving a 429 status code
     * @throws ErrorResponseBody When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public CreateGroupResponseSchema post(@jakarta.annotation.Nonnull final CreateGroupRequestSchema body) {
        return post(body, null);
    }
    /**
     * Create a new group
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link CreateGroupResponseSchema}
     * @throws ErrorResponseBody When receiving a 400 status code
     * @throws ErrorResponseBody When receiving a 401 status code
     * @throws ErrorResponseBody When receiving a 403 status code
     * @throws ErrorResponseBody When receiving a 404 status code
     * @throws ErrorResponseBody When receiving a 405 status code
     * @throws ErrorResponseBody When receiving a 429 status code
     * @throws ErrorResponseBody When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public CreateGroupResponseSchema post(@jakarta.annotation.Nonnull final CreateGroupRequestSchema body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
        return this.requestAdapter.send(requestInfo, errorMapping, CreateGroupResponseSchema::createFromDiscriminatorValue);
    }
    /**
     * List Groups
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * List Groups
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
     * Create a new group
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final CreateGroupRequestSchema body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Create a new group
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final CreateGroupRequestSchema body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link GroupsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public GroupsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new GroupsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * List Groups
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class GetQueryParameters implements QueryParameters {
        @jakarta.annotation.Nullable
        public String after;
        @jakarta.annotation.Nullable
        public String before;
        @jakarta.annotation.Nonnull
        public GetExpandQueryParameterType[] expand;
        /**
         * The number of records returned in a response. Value between 1 and 100. Defaults to 25.
         */
        @jakarta.annotation.Nullable
        public Integer limit;
        /**
         * Filter by owner ID or value.
         */
        @jakarta.annotation.Nullable
        public String owner;
        /**
         * Search by group name.
         */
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
            allQueryParams.put("owner", owner);
            allQueryParams.put("search", search);
            allQueryParams.put("expand", expand);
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
