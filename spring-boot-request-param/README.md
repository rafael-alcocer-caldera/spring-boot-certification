# 🛠 🚀 Spring Boot Certification 🚀 🛠
Exercises for Spring Certified Professional 2024 [v2]

## ✅ @RequestParam ✅

✅ Is used to extract query parameters or form data from an HTTP request and bind them to a controller method parameter (e.g., `/api/users?id=6`).

✅ It is primarily used for searching, sorting, filtering, and pagination.

✅ Request parameters are mandatory by default, `@RequestParam(required=true)`.

### Example 01

- By default, Spring expects the URL variable (`name`) to perfectly match your Java variable name (`name`).
- Method parameter name is automatically added by Spring to the URI after the query delimiter or query separator or question mark (`?`).
- Request: `GET /users?name=Alice HTTP/1.1`

```java
// URI: /users?name=Alice
@GetMapping("/users")
public String getUserByName(@RequestParam String name) {
    return "Hello, " + name; // Returns "Hello, Alice"
}
```

#### Browser Output

[http://localhost:8080/users?name=Alice](http://localhost:8080/users?name=Alice)

<p>
    <img src="images/example-01.png" alt="Example 01 Output" width="500">
</p>

## Example 02

- If a client calls `/users?any=Alice` instead of `/users?name=Alice`, Spring throws a 400 Bad request error.
- The request to `/users?any=Alice` simply does not match with `/users?name=Alice`.

```log
2026-11-29 14:26:31.678  WARN 28059 --- [nio-8080-exec-2] .w.s.m.s.DefaultHandlerExceptionResolver : Resolved [org.springframework.web.bind.MissingServletRequestParameterException: Required request parameter 'name' for method parameter type String is not present]
```

#### Browser Output

[http://localhost:8080/users?any=Alice](http://localhost:8080/users?any=Alice)

<p>
    <img src="images/example-02.png" alt="Example 02 Output" width="500">
</p>

### Example 03

- If the URL variable differ your Java variable name, declare the URL parameter name explicitly.
- URL variable name: `q`
- Java variable name: `searchTerm`
- You need to name it explicitly: `@RequestParam("q")`

```java
// URI: /search?q=Spring
@GetMapping("/search")
public String search(@RequestParam("q") String searchTerm) {
    return "Searching for: " + searchTerm;
}
```

#### Browser Output

[http://localhost:8080/search?q=Spring](http://localhost:8080/search?q=Spring)

<p>
    <img src="images/example-03.png" alt="Example 03 Output" width="500">
</p>

### Example 04

- By default, `@RequestParam` variables are mandatory (`required=true`). 
- If the parameter is missing from the URL, Spring throws a 400 Bad Request error. 
- Turn this off for optional fields `@RequestParam(required=false)`:

```java
// URI: /items
// URI: /items?category=electronics
@GetMapping("/items")
public String getItems(@RequestParam(required=false) String category) {
    return "Category: " + (category != null ? category : "All");
}
```

#### Browser Output

[http://localhost:8080/items](http://localhost:8080/items)

<p>
    <img src="images/example-04-items.png" alt="Example 04 Output" width="500">
</p>

#### Browser Output

[http://localhost:8080/items?category=electronics](http://localhost:8080/items?category=electronics)

<p>
    <img src="images/example-04-items-category-electronics.png" alt="Example 04 Output" width="500">
</p>

### Example 05

- Setting a fallback value automatically makes the parameter optional. 
- If the parameter is missing, Spring falls back to your specified string.

```java
// URI: /products (defaults to page 0)
// URI: /products?page=0
@GetMapping("/products")
public String getProducts(@RequestParam(defaultValue = "0") int page) {
  return "Viewing page: " + page;
}
```

#### Browser Output

[http://localhost:8080/products](http://localhost:8080/products)

<p>
    <img src="images/example-05-products.png" alt="Example 05 Output" width="500">
</p>

#### Browser Output

[http://localhost:8080/products?page=13](http://localhost:8080/products?page=13)

<p>
    <img src="images/example-05-products-page-13.png" alt="Example 05 Output" width="500">
</p>

### Example 06

- Another way for setting a fallback value automatically makes the parameter optional.
- If the parameter is missing, Spring falls back to your specified string.

```java
// Example 06
// URI: /sortby (defaults Generic)
// URI: /sortby?brand
@GetMapping("/sortby")
public String sortBy(@RequestParam Optional<String> brand) {
    return "Brand name: " + brand.orElse("Generic");
}
```

- Default

#### Browser Output

[http://localhost:8080/sortby](http://localhost:8080/sortby)

<p>
    <img src="images/example-06-a.png" alt="Example 06 Output" width="500">
</p>

- Non default

#### Browser Output

[http://localhost:8080/sortby?brand=rac](http://localhost:8080/sortby?brand=rac)

<p>
    <img src="images/example-06-b.png" alt="Example 06 Output" width="500">
</p>

### Example 07

- All Parameters (Map): Grab an unknown or highly dynamic number of query parameters as key-value pairs:

```java
// Example 07
// URI: /filter?country=mx&state=cdmx&cp=13000
// URI: /filter
@GetMapping("/filter")
public Map<String, String> getAllParams(@RequestParam Map<String, String> allParams) {
    return allParams; // Contains everything passed in the query string
}
```

#### Browser Output

[http://localhost:8080/filter?country=mx&state=cdmx&cp=13000](http://localhost:8080/filter?country=mx&state=cdmx&cp=13000)

<p>
    <img src="images/example-07-filter-country-state-cp.png" alt="Example 07 Output" width="500">
</p>

#### Browser Output

[http://localhost:8080/filter](http://localhost:8080/filter)

<p>
    <img src="images/example-07-filter.png" alt="Example 07 Output" width="500">
</p>

### Example 08

- Naming Pitfall:
  - If you make the mistake of naming it `@RequestParam("categories") Map<String, String> requestParams`, 
    Spring will strictly look for the text segment of `{categories}` and try to force that word into a Map.
  - Since it cannot cast a simple String to a dictionary, the DispatcherServlet customs collapse, throwing exactly the `MissingServletRequestParameterException` (There was an unexpected error (type=Bad Request, status=400)).

```java
// Example 08
// URI: /categories?sports=football&technology=ai&music=rock
// URI: /categories
@GetMapping("/categories")
public Map<String, String> getCategories(@RequestParam("categories") Map<String, String> requestParams) {
    return requestParams;
}
```

#### Browser Output

[http://localhost:8080/categories?sports=football&technology=ai&music=rock](http://localhost:8080/categories?sports=football&technology=ai&music=rock)

<p>
    <img src="images/example-08-categories-sports-technology-music.png" alt="Example 08 Output" width="500">
</p>

```log
2026-11-29 01:09:33.255  WARN 10179 --- [nio-8080-exec-1] .w.s.m.s.DefaultHandlerExceptionResolver : Resolved [org.springframework.web.bind.MissingServletRequestParameterException: Required request parameter 'categories' for method parameter type Map is not present]
```

#### Browser Output

[http://localhost:8080/categories](http://localhost:8080/categories)

<p>
    <img src="images/example-08-categories.png" alt="Example 08 Output" width="500">
</p>

```log
2026-11-29 01:15:27.608  WARN 10647 --- [nio-8080-exec-1] .w.s.m.s.DefaultHandlerExceptionResolver : Resolved [org.springframework.web.bind.MissingServletRequestParameterException: Required request parameter 'categories' for method parameter type Map is not present]
```

### Example 09

- Multiple Values (Lists): Pass multiple values for a single parameter key.
- `/tags?names=tech,news or /tags?names=tech&names=news`:

```java
// Example 09
// URI: /tags?names=tech,news
// URI: /tags?names=tech&names=news
// URI: /tags
@GetMapping("/tags")
public List<String> getTags(@RequestParam List<String> names) {
    return names;
}
```

#### Browser Output

[http://localhost:8080/tags?names=tech,news](http://localhost:8080/tags?names=tech,news)

<p>
    <img src="images/example-09-tags-01.png" alt="Example 09 Output" width="500">
</p>

#### Browser Output

[http://localhost:8080/tags?names=tech&names=news](http://localhost:8080/tags?names=tech&names=news)

<p>
    <img src="images/example-09-tags-02.png" alt="Example 09 Output" width="500">
</p>

#### Browser Output

[http://localhost:8080/tags](http://localhost:8080/tags)

<p>
    <img src="images/example-09-tags-03.png" alt="Example 09 Output" width="500">
</p>

```log
2026-11-29 10:00:52.889  WARN 21351 --- [nio-8080-exec-1] .w.s.m.s.DefaultHandlerExceptionResolver : Resolved [org.springframework.web.bind.MissingServletRequestParameterException: Required request parameter 'names' for method parameter type List is not present]
```
