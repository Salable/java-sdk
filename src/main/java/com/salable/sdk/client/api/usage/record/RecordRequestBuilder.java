package com.salable.sdk.client.api.usage.record;

import com.microsoft.kiota.BaseRequestBuilder;
import com.microsoft.kiota.BaseRequestConfiguration;
import com.microsoft.kiota.HttpMethod;
import com.microsoft.kiota.RequestAdapter;
import com.microsoft.kiota.RequestInformation;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParsableFactory;
import com.salable.sdk.client.models.ErrorResponseBody;
import com.salable.sdk.client.models.RecordUsageRequestSchema;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
/**
 * Builds and executes requests for operations under /api/usage/record
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public class RecordRequestBuilder extends BaseRequestBuilder {
    /**
     * Instantiates a new {@link RecordRequestBuilder} and sets the default values.
     * @param pathParameters Path parameters for the request
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public RecordRequestBuilder(@jakarta.annotation.Nonnull final HashMap<String, Object> pathParameters, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/api/usage/record", pathParameters);
    }
    /**
     * Instantiates a new {@link RecordRequestBuilder} and sets the default values.
     * @param rawUrl The raw URL to use for the request builder.
     * @param requestAdapter The request adapter to use to execute the requests.
     */
    public RecordRequestBuilder(@jakarta.annotation.Nonnull final String rawUrl, @jakarta.annotation.Nonnull final RequestAdapter requestAdapter) {
        super(requestAdapter, "{+baseurl}/api/usage/record", rawUrl);
    }
    /**
     * Increment usage on a line item for an owner. The request will be sent to a queue where it will be processed. Use /usage-records to confirm the usage was incremented.
     * @param body The request body
     * @throws ErrorResponseBody When receiving a 400 status code
     * @throws ErrorResponseBody When receiving a 401 status code
     * @throws ErrorResponseBody When receiving a 403 status code
     * @throws ErrorResponseBody When receiving a 404 status code
     * @throws ErrorResponseBody When receiving a 405 status code
     * @throws ErrorResponseBody When receiving a 409 status code
     * @throws ErrorResponseBody When receiving a 429 status code
     * @throws ErrorResponseBody When receiving a 500 status code
     */
    public void post(@jakarta.annotation.Nonnull final RecordUsageRequestSchema body) {
        post(body, null);
    }
    /**
     * Increment usage on a line item for an owner. The request will be sent to a queue where it will be processed. Use /usage-records to confirm the usage was incremented.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @throws ErrorResponseBody When receiving a 400 status code
     * @throws ErrorResponseBody When receiving a 401 status code
     * @throws ErrorResponseBody When receiving a 403 status code
     * @throws ErrorResponseBody When receiving a 404 status code
     * @throws ErrorResponseBody When receiving a 405 status code
     * @throws ErrorResponseBody When receiving a 409 status code
     * @throws ErrorResponseBody When receiving a 429 status code
     * @throws ErrorResponseBody When receiving a 500 status code
     */
    public void post(@jakarta.annotation.Nonnull final RecordUsageRequestSchema body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
        Objects.requireNonNull(body);
        final RequestInformation requestInfo = toPostRequestInformation(body, requestConfiguration);
        final HashMap<String, ParsableFactory<? extends Parsable>> errorMapping = new HashMap<String, ParsableFactory<? extends Parsable>>();
        errorMapping.put("400", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("401", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("403", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("404", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("405", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("409", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("429", ErrorResponseBody::createFromDiscriminatorValue);
        errorMapping.put("500", ErrorResponseBody::createFromDiscriminatorValue);
        this.requestAdapter.sendPrimitive(requestInfo, errorMapping, Void.class);
    }
    /**
     * Increment usage on a line item for an owner. The request will be sent to a queue where it will be processed. Use /usage-records to confirm the usage was incremented.
     * @param body The request body
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final RecordUsageRequestSchema body) {
        return toPostRequestInformation(body, null);
    }
    /**
     * Increment usage on a line item for an owner. The request will be sent to a queue where it will be processed. Use /usage-records to confirm the usage was incremented.
     * @param body The request body
     * @param requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return a {@link RequestInformation}
     */
    @jakarta.annotation.Nonnull
    public RequestInformation toPostRequestInformation(@jakarta.annotation.Nonnull final RecordUsageRequestSchema body, @jakarta.annotation.Nullable final java.util.function.Consumer<PostRequestConfiguration> requestConfiguration) {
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
     * @return a {@link RecordRequestBuilder}
     */
    @jakarta.annotation.Nonnull
    public RecordRequestBuilder withUrl(@jakarta.annotation.Nonnull final String rawUrl) {
        Objects.requireNonNull(rawUrl);
        return new RecordRequestBuilder(rawUrl, requestAdapter);
    }
    /**
     * Configuration for the request such as headers, query parameters, and middleware options.
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public class PostRequestConfiguration extends BaseRequestConfiguration {
    }
}
