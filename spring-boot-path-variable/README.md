# 🛠 🚀 Spring Boot Certification 🚀 🛠
Exercises for Spring Certified Professional 2024 [v2]

## ✅ @PathVariable ✅

✅ Is used to extract dynamic values directly from the URL path and bind them to a controller method parameter (e.g., `/api/users/6`).

✅ It is primarily used to identify a specific resource.

✅ Path variables are mandatory by default, `@PathVariable(required=true)`.

### Example 01

- If the value of the placeholder (`{name}`) matches the name of the method parameter (`name`), then we can omit the value in the `@PathVariable` annotation.
- Drop annotation value if it matches method parameter name.
- Request: `GET /hello/World HTTP/1.1`

```java
// URI: /hello/World
@GetMapping("/hello/{name}")
public String hello(@PathVariable String name) {
    return "Hello " + name + "!"; // Returns "Hello World!"
}
```

#### Browser Output

[http://localhost:8080/hello/World](http://localhost:8080/hello/World)

<p>
    <img src="images/example-01.png" alt="Example 01 Output" width="500">
</p>

### Example 02

- If a client calls `/hello` instead of `/hello/something`, Spring throws a 404 Not Found error.
- The request to `/hello` simply does not match with `/hello/something`.

```log
There was an unexpected error (type=Not Found, status=404).
```

#### Browser Output

[http://localhost:8080/hello](http://localhost:8080/hello)

<p>
    <img src="images/example-02.png" alt="Example 02 Output" width="500">
</p>

### Example 03

- If the value of the placeholder `{whoever}` does NOT match the name of the method parameter `name`, then we cannot omit the value in the `@PathVariable` annotation and we must specify the same placeholder name: 
  - URI: `/hi/{whoever}`
  - `@PathVariable("whoever")`
- If the method parameter names do not match the placeholder names in the URL pattern, you must explicitly state the variable name inside the annotation.

```java
// URI: /hi/everyone
@GetMapping("/hi/{whoever}")
public String hi(@PathVariable("whoever") String name) {
    return "hi " + name + "!";
}
```

#### Browser Output

[http://localhost:8080/hi/everyone](http://localhost:8080/hi/everyone)

<p>
    <img src="images/example-03.png" alt="Example 03 Output" width="500">
</p>

### Example 04

- By default, `@PathVariable` variables are mandatory (`required=true`).
- If the value is missing from the URL, Spring throws a 404 Not found error.
- Turn this off for optional fields `@PathVariable(required=false)`:

```java
// URI: /required
// URI: /required/true
@GetMapping("/required/{b}")
public String hi(@PathVariable(required = false) boolean b) {
    return "required: " + b;
}
```

- Request to `/required` instead of `/required/boolean`, Spring throws a 404 Not Found error.

#### Browser Output

[http://localhost:8080/required](http://localhost:8080/required)

<p>
    <img src="images/example-04-not-found-404.png" alt="Example 04 Output" width="500">
</p>

```log
There was an unexpected error (type=Not Found, status=404).
```

- Request to `/required/string` instead of `/required/boolean`, Spring throws a 400 Bad Request error.

#### Browser Output

[http://localhost:8080/required/string](http://localhost:8080/required/string)

<p>
    <img src="images/example-04-bad-request-400.png" alt="Example 04 Output" width="500">
</p>

```log
    There was an unexpected error (type=Bad Request, status=400).
    
    2026-11-28 01:41:08.536  WARN 63021 --- [nio-8080-exec-1] .w.s.m.s.DefaultHandlerExceptionResolver : Resolved [org.springframework.web.method.annotation.MethodArgumentTypeMismatchException: Failed to convert value of type 'java.lang.String' to required type 'boolean'; nested exception is java.lang.IllegalArgumentException: Invalid boolean value [string]]
```

- Request to `/required/false`, Spring returns a 200 OK response.

#### Browser Output

[http://localhost:8080/required/false](http://localhost:8080/required/false)

<p>
    <img src="images/example-04-ok-false.png" alt="Example 04 Output" width="500">
</p>

- Request to `/required/true`, Spring returns a 200 OK response.

#### Browser Output

[http://localhost:8080/required/true](http://localhost:8080/required/true)

<p>
    <img src="images/example-04-ok-true.png" alt="Example 04 Output" width="500">
</p>

### Example 05

 - To avoid 404 Not Found error when using `@PathVariable(required=false)`, 
   you can define multiple routes in the `@GetMapping` annotation, 
   allowing the method to accept both formats of URL.

```java
@GetMapping(value = {"/user/id", "/user/id/{id}"}) // <--- Maps both options
public String userId(@PathVariable(required=false) Integer id) {
    if (id == null) {
        // client called /user/id
        return "client called /user/id";
    }

    // client called /user/id/1234567890
    return "client called /user/id/" + id;
}
```

#### Browser Output

[http://localhost:8080/user/id](http://localhost:8080/user/id)

<p>
    <img src="images/example-05-user-id.png" alt="Example 05 Output" width="500">
</p>

#### Browser Output

[http://localhost:8080/user/id/1234567890](http://localhost:8080/user/id/1234567890)

<p>
    <img src="images/example-05-user-id-1234567890.png" alt="Example 05 Output" width="500">
</p>

### Example 06

#### Security Notes:

- Note that I changed the data type from `int` to `Integer`.
- If you leave it as the primitive `int` and the variable arrives as null, Spring will fail internally when trying to assign a null value to a primitive type.
- Spring will throw an HTTP Status 500 Internal Server Error.

```java
@GetMapping(value = {"/primitive/id", "/primitive/id/{id}"})
public String userId(@PathVariable(required=false) int id) {
    return "only works if client calls /primitive/id/any-number, otherwise Spring will throw an HTTP Status 500 Internal Server Error";
}
```

#### Browser Output

[http://localhost:8080/primitive/id](http://localhost:8080/primitive/id)

<p>
    <img src="images/example-06-primitive-id-server-error-500.png" alt="Example 06 Output" width="500">
</p>

```log
2026-11-28 09:26:18.141 ERROR 78383 --- [nio-8080-exec-1] o.a.c.c.C.[.[.[/].[dispatcherServlet]    : Servlet.service() for servlet [dispatcherServlet] in context with path [] threw exception [Request processing failed; nested exception is java.lang.IllegalStateException: Optional int parameter 'id' is present but cannot be translated into a null value due to being declared as a primitive type. Consider declaring it as object wrapper for the corresponding primitive type.] with root cause

java.lang.IllegalStateException: Optional int parameter 'id' is present but cannot be translated into a null value due to being declared as a primitive type. Consider declaring it as object wrapper for the corresponding primitive type.
	at org.springframework.web.method.annotation.AbstractNamedValueMethodArgumentResolver.handleNullValue(AbstractNamedValueMethodArgumentResolver.java:263) ~[spring-web-5.3.23.jar:5.3.23]
	at org.springframework.web.method.annotation.AbstractNamedValueMethodArgumentResolver.resolveArgument(AbstractNamedValueMethodArgumentResolver.java:116) ~[spring-web-5.3.23.jar:5.3.23]
	at org.springframework.web.method.support.HandlerMethodArgumentResolverComposite.resolveArgument(HandlerMethodArgumentResolverComposite.java:122) ~[spring-web-5.3.23.jar:5.3.23]
	at org.springframework.web.method.support.InvocableHandlerMethod.getMethodArgumentValues(InvocableHandlerMethod.java:179) ~[spring-web-5.3.23.jar:5.3.23]
	at org.springframework.web.method.support.InvocableHandlerMethod.invokeForRequest(InvocableHandlerMethod.java:146) ~[spring-web-5.3.23.jar:5.3.23]
	at org.springframework.web.servlet.mvc.method.annotation.ServletInvocableHandlerMethod.invokeAndHandle(ServletInvocableHandlerMethod.java:117) ~[spring-webmvc-5.3.23.jar:5.3.23]
	at org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerAdapter.invokeHandlerMethod(RequestMappingHandlerAdapter.java:895) ~[spring-webmvc-5.3.23.jar:5.3.23]
	at org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerAdapter.handleInternal(RequestMappingHandlerAdapter.java:808) ~[spring-webmvc-5.3.23.jar:5.3.23]
	at org.springframework.web.servlet.mvc.method.AbstractHandlerMethodAdapter.handle(AbstractHandlerMethodAdapter.java:87) ~[spring-webmvc-5.3.23.jar:5.3.23]
	at org.springframework.web.servlet.DispatcherServlet.doDispatch(DispatcherServlet.java:1071) ~[spring-webmvc-5.3.23.jar:5.3.23]
	at org.springframework.web.servlet.DispatcherServlet.doService(DispatcherServlet.java:964) ~[spring-webmvc-5.3.23.jar:5.3.23]
	at org.springframework.web.servlet.FrameworkServlet.processRequest(FrameworkServlet.java:1006) ~[spring-webmvc-5.3.23.jar:5.3.23]
	at org.springframework.web.servlet.FrameworkServlet.doGet(FrameworkServlet.java:898) ~[spring-webmvc-5.3.23.jar:5.3.23]
	at javax.servlet.http.HttpServlet.service(HttpServlet.java:670) ~[tomcat-embed-core-9.0.68.jar:4.0.FR]
	at org.springframework.web.servlet.FrameworkServlet.service(FrameworkServlet.java:883) ~[spring-webmvc-5.3.23.jar:5.3.23]
	at javax.servlet.http.HttpServlet.service(HttpServlet.java:779) ~[tomcat-embed-core-9.0.68.jar:4.0.FR]
	at org.apache.catalina.core.ApplicationFilterChain.internalDoFilter(ApplicationFilterChain.java:227) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:162) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at org.apache.tomcat.websocket.server.WsFilter.doFilter(WsFilter.java:53) ~[tomcat-embed-websocket-9.0.68.jar:9.0.68]
	at org.apache.catalina.core.ApplicationFilterChain.internalDoFilter(ApplicationFilterChain.java:189) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:162) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at org.springframework.web.filter.RequestContextFilter.doFilterInternal(RequestContextFilter.java:100) ~[spring-web-5.3.23.jar:5.3.23]
	at org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:117) ~[spring-web-5.3.23.jar:5.3.23]
	at org.apache.catalina.core.ApplicationFilterChain.internalDoFilter(ApplicationFilterChain.java:189) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:162) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at org.springframework.web.filter.FormContentFilter.doFilterInternal(FormContentFilter.java:93) ~[spring-web-5.3.23.jar:5.3.23]
	at org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:117) ~[spring-web-5.3.23.jar:5.3.23]
	at org.apache.catalina.core.ApplicationFilterChain.internalDoFilter(ApplicationFilterChain.java:189) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:162) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at org.springframework.web.filter.CharacterEncodingFilter.doFilterInternal(CharacterEncodingFilter.java:201) ~[spring-web-5.3.23.jar:5.3.23]
	at org.springframework.web.filter.OncePerRequestFilter.doFilter(OncePerRequestFilter.java:117) ~[spring-web-5.3.23.jar:5.3.23]
	at org.apache.catalina.core.ApplicationFilterChain.internalDoFilter(ApplicationFilterChain.java:189) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at org.apache.catalina.core.ApplicationFilterChain.doFilter(ApplicationFilterChain.java:162) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at org.apache.catalina.core.StandardWrapperValve.invoke(StandardWrapperValve.java:197) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at org.apache.catalina.core.StandardContextValve.invoke(StandardContextValve.java:97) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at org.apache.catalina.authenticator.AuthenticatorBase.invoke(AuthenticatorBase.java:541) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at org.apache.catalina.core.StandardHostValve.invoke(StandardHostValve.java:135) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at org.apache.catalina.valves.ErrorReportValve.invoke(ErrorReportValve.java:92) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at org.apache.catalina.core.StandardEngineValve.invoke(StandardEngineValve.java:78) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at org.apache.catalina.connector.CoyoteAdapter.service(CoyoteAdapter.java:360) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at org.apache.coyote.http11.Http11Processor.service(Http11Processor.java:399) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at org.apache.coyote.AbstractProcessorLight.process(AbstractProcessorLight.java:65) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at org.apache.coyote.AbstractProtocol$ConnectionHandler.process(AbstractProtocol.java:893) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at org.apache.tomcat.util.net.NioEndpoint$SocketProcessor.doRun(NioEndpoint.java:1789) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at org.apache.tomcat.util.net.SocketProcessorBase.run(SocketProcessorBase.java:49) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at org.apache.tomcat.util.threads.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1191) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at org.apache.tomcat.util.threads.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:659) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at org.apache.tomcat.util.threads.TaskThread$WrappingRunnable.run(TaskThread.java:61) ~[tomcat-embed-core-9.0.68.jar:9.0.68]
	at java.base/java.lang.Thread.run(Thread.java:833) ~[na:na]
```

- But calling `/primitive/id/any-number` works fine, returning a 200 OK response.

[http://localhost:8080/primitive/id/6](http://localhost:8080/primitive/id/6)

<p>
    <img src="images/example-06-primitive-id-any-number.png" alt="Example 06 Output" width="500">
</p>

### Example 07

- If a client calls /api/articles instead of /api/articles/5, Spring throws a 404 Not Found error.
- You can allow missing fields by defining multiple routes and applying Java's Optional wrapper like this:

```java
@GetMapping({
        "/api/articles",
        "/api/articles/{articleId}"
})
public String getArticle(@PathVariable Optional<Integer> articleId) {
    if (articleId.isPresent()) {
        return "Article ID: " + articleId.get();
    }

    return "All Articles";
        
    // Can be replaced with single expression in functional style using Optional.map and Optional.orElse:
    // return articleId.map(integer -> "Article ID: " + integer).orElse("All Articles");
}
```

#### Browser Output

[http://localhost:8080/api/articles](http://localhost:8080/api/articles)

<p>
    <img src="images/example-07-all-articles.png" alt="Example 07 Output" width="500">
</p>

#### Browser Output

[http://localhost:8080/api/articles/5](http://localhost:8080/api/articles/5)

<p>
    <img src="images/example-07-article-id-5.png" alt="Example 07 Output" width="500">
</p>

### Example 08

- If your path contains dynamic structures or multiple variables that change frequently, you can intercept them into a Map<String, String> without defining explicit parameters:

```java
@GetMapping("/metadata/{category}/{type}/{format}")
public Map<String, String> getMetadata(@PathVariable Map<String, String> pathVars) {
    // pathVars contains keys: "category", "type", "format"
    return pathVars;
}
```

#### Browser Output

http://localhost:8080/metadata/category/type/format

<p>
    <img src="images/example-08.png" alt="Example 08 Output" width="500">
</p>

### Example 09

- Naming Pitfall:
  - If you make the mistake of naming it `@PathVariable("category") Map<String, String> pathVars`, 
    Spring will strictly look for the text segment of `{category}` and try to force that word into a Map.
  - Since it cannot cast a simple String to a dictionary, the DispatcherServlet customs collapse, throwing exactly the `MethodArgumentConversionNotSupportedException` (HTTP Status 500 Internal Server Error).

```java
@GetMapping("/category/{category}/{type}/{format}")
public Map<String, String> getCategory(@PathVariable("category") Map<String, String> pathVars) {
    return pathVars;
}
```

#### Browser Output

http://localhost:8080/metadata/category/type/format

<p>
    <img src="images/example-09-server-error-500.png" alt="Example 09 Output" width="500">
</p>

```log
2026-11-28 12:20:02.932  WARN 85134 --- [nio-8080-exec-2] .w.s.m.s.DefaultHandlerExceptionResolver : Resolved [org.springframework.web.method.annotation.MethodArgumentConversionNotSupportedException: Failed to convert value of type 'java.lang.String' to required type 'java.util.Map'; nested exception is java.lang.IllegalStateException: Cannot convert value of type 'java.lang.String' to required type 'java.util.Map': no matching editors or conversion strategy found]
```

### Example 10

- Extracting All Variables as a List of Strings

```java
@GetMapping("/list/strings/{params}")
public List<String> getListOfStrings(@PathVariable List<String> params) {
    // If URI is: /list/prod,dev,qa
    // params will have: ["prod", "dev", "qa"]
    return params;
}
```

#### Browser Output

http://localhost:8080/list/strings/prod,dev,qa

<p>
    <img src="images/example-10-list-of-strings.png" alt="Example 10 Output" width="500">
</p>

#### Browser Output

http://localhost:8080/list/strings/1,2,3

<p>
    <img src="images/example-10-list-of-numbers.png" alt="Example 10 Output" width="500">
</p>

## Example 11

- Extracting All Variables as a List of Integers

```java
@GetMapping("/list/integers/{params}")
public List<Integer> getListOfIntegers(@PathVariable List<Integer> params) {
    // If URI is: /list/1,2,3
    // params will have: [1, 2, 3]
    return params;
}
```

#### Browser Output

http://localhost:8080/list/integers/1,2,3

<p>
    <img src="images/example-11-list-of-numbers.png" alt="Example 11 Output" width="500">
</p>

#### Browser Output

- Sending a non-integer value in the URL will result in a 400 Bad Request error.

http://localhost:8080/list/integers/prod,dev,qa

<p>
    <img src="images/example-11-list-of-strings.png" alt="Example 11 Output" width="500">
</p>

```log
2026-11-28 12:46:08.406  WARN 87437 --- [nio-8080-exec-6] .w.s.m.s.DefaultHandlerExceptionResolver : Resolved [org.springframework.web.method.annotation.MethodArgumentTypeMismatchException: Failed to convert value of type 'java.lang.String' to required type 'java.util.List'; nested exception is java.lang.NumberFormatException: For input string: "prod,dev,qa"]
```
