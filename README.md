# Salable Java SDK

The official Java SDK for the [Salable](https://salable.app) API. An easy, type-safe wrapper that makes it simple to manage products, plans, subscriptions, and more.

## Getting Started

### Installation

Add to your `pom.xml`:

```xml
<dependency>
  <groupId>com.salable</groupId>
  <artifactId>salable-sdk</artifactId>
  <version>LATEST</version>
</dependency>
```

### Initialisation

```java
import com.salable.sdk.Salable;

var salable = new Salable("your-api-key");
```

> Your API key is sent as a `Bearer` token on every request. Keep it secure and out of version control.

## CRUD Pattern

| Operation | Method | Example |
|-----------|--------|---------|
| List all  | `.get(null)` | `salable.api.products().get(null)` |
| Get one   | `.byId(id).get(null)` | `salable.api.products().byId(id).get(null)` |
| Create    | `.post(body, null)` | `salable.api.products().post(body, null)` |
| Update    | `.byId(id).put(body, null)` | `salable.api.products().byId(id).put(body, null)` |
| Delete    | `.byId(id).delete(null)` | `salable.api.products().byId(id).delete(null)` |

## Error Handling

All methods throw an `ApiException` for non-2xx responses:

```java
try {
    var product = salable.api.products().byId("product-id").get(null);
} catch (ApiException e) {
    System.err.println("API error: " + e.getMessage());
}
```

## Query Parameters

```java
var config = new ProductsRequestBuilderGetRequestConfiguration();
config.queryParameters.limit = "20";
config.queryParameters.after = "cursor-from-previous-page";
var products = salable.api.products().get(config);
```
