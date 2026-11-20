package com.salable.sdk.client.api.currencyoptions;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.QueryParameters;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import com.salable.sdk.client.api.currencyoptions.item.CurrencyOptionsItemRequestBuilder;
import com.salable.sdk.client.models.ErrorResponseBody;
import com.salable.sdk.client.models.GetCurrencyOptionsListSchema;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /api/currency-options
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CurrencyOptionsRequestBuilder extends BaseRequestBuilder {
    /**
     * Gets an item from the com.salable.sdk.client.api.currencyOptions.item collection
     * @param id Resource ID
     * @return a {@link CurrencyOptionsItemRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CurrencyOptionsItemRequestBuilder byId(@jakarta.annotation.Nonnull final String id) {
        Objects.requireNonNull(id);
        final HashMap<String, Object> urlTplParams = new HashMap<String, Object>(this.pathParameters);
        urlTplParams.put("id", id);
        return new CurrencyOptionsItemRequestBuilder(urlTplParams, requestAdapter);
    }
    /**
     * Instantiates a new {@link CurrencyOptionsRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CurrencyOptionsRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/api/currency-options{?after*,before*,expand,limit*,price*,priceId*}", pathParameters);
    }
    /**
     * Instantiates a new {@link CurrencyOptionsRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public CurrencyOptionsRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/api/currency-options{?after*,before*,expand,limit*,price*,priceId*}", rawUrl);
    }
    /**
     * List Currency Options
     * @return a {@link GetCurrencyOptionsListSchema}
     * @throws ErrorResponseBody When receiving a 400 status code
     * @throws ErrorResponseBody When receiving a 401 status code
     * @throws ErrorResponseBody When receiving a 403 status code
     * @throws ErrorResponseBody When receiving a 404 status code
     * @throws ErrorResponseBody When receiving a 405 status code
     * @throws ErrorResponseBody When receiving a 429 status code
     * @throws ErrorResponseBody When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public GetCurrencyOptionsListSchema get() {
        return get(null);
    }
    /**
     * List Currency Options
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link GetCurrencyOptionsListSchema}
     * @throws ErrorResponseBody When receiving a 400 status code
     * @throws ErrorResponseBody When receiving a 401 status code
     * @throws ErrorResponseBody When receiving a 403 status code
     * @throws ErrorResponseBody When receiving a 404 status code
     * @throws ErrorResponseBody When receiving a 405 status code
     * @throws ErrorResponseBody When receiving a 429 status code
     * @throws ErrorResponseBody When receiving a 500 status code
     */
    @jakarta.annotation.Nullable
    public GetCurrencyOptionsListSchema get(@jakarta.annotation.Nullable final java.util.function.Consumer<GetRequestConfiguration> requestConfiguration) {
        final RequestInformation requestInfo = toGetRequestInformation(requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("401", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("403", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("404", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("405", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("429", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("500", ErrorResponseBody::createFromDiscriminatorValue);
        return this.requestAdapter.send(requestInfo, errorMapping, GetCurrencyOptionsListSchema::createFromDiscriminatorValue);
    }
    /**
     * List Currency Options
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toGetRequestInformation() {
        return toGetRequestInformation(null);
    }
    /**
     * List Currency Options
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
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param rawUrl The raw URL to use for the request builder.
     * @return a {@link CurrencyOptionsRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public CurrencyOptionsRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new CurrencyOptionsRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * List Currency Options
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
         * Returns only currency options linked to this price ID.
         */
        @jakarta.annotation.Nullable
        public String price;
        /**
         * Deprecated: use `price` instead.
         * @deprecated
         * 
         */
        @Deprecated
        @jakarta.annotation.Nullable
        public String priceId;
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
            allQueryParams.put("price", price);
            allQueryParams.put("priceId", priceId);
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
}
