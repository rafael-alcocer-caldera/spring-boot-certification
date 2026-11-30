/**
 * Copyright [2026] [RAFAEL ALCOCER CALDERA]
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package rafael.alcocer.caldera.spring.boot.path.variable.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
public class PathVariableController {

    // Example 01
    // If the value of the placeholder {name} matches the name of the method parameter name,
    // then we can omit the value in the @PathVariable annotation.
    // Drop annotation value if it matches method parameter name
    @GetMapping("/hello/{name}")
    public String hello(@PathVariable String name) {
        return "Hello " + name + "!";
    }

    // Example 02
    // If the value of the placeholder {whoever} does NOT match the name of the method parameter name,
    // then we cannot omit the value in the @PathVariable annotation and we must specify the same placeholder name: @PathVariable("whoever")
    // - If the method parameter names do not match the placeholder names in the URL pattern, you must explicitly state the variable name inside the annotation.
    @GetMapping("/hi/{whoever}")
    public String hi(@PathVariable("whoever") String name) {
        return "hi " + name + "!";
    }

    // Example 04
    // - `@PathVariable(required=false)`
    // Request to `/required` instead of `/required/boolean`, Spring throws a 404 Not Found error.
    // Request to `/required/string` instead of `/required/boolean`, Spring throws a 400 Bad Request error.
    @GetMapping("/required/{b}")
    public String hi(@PathVariable(required = false) boolean b) {
        return "required: " + b;
    }

    // Example 05
    // - `@PathVariable(required=false)`
    // Request to `/user/id` instead of `/user/id/1234567890`, Spring does NOT throw a 404 Not Found error.
    @GetMapping(value = {"/user/id", "/user/id/{id}"}) // <--- Maps both options
    public String userId(@PathVariable(required=false) Integer id) {
        if (id == null) {
            // client called /user/id
            return "client called /user/id";
        }

        // client called /user/id/1234567890
        return "client called /user/id/" + id;
    }

    // Example 06
    // - `@PathVariable(required=false)`
    // - If you leave it as the primitive `int` and the variable arrives as null, Spring will fail internally when trying to assign a null value to a primitive type.
    // - Spring will throw an HTTP Status 500 Internal Server Error.
    // - But calling `/primitive/id/any-number` works fine, returning a 200 OK response.
    @GetMapping(value = {"/primitive/id", "/primitive/id/{id}"})
    public String userId(@PathVariable(required=false) int id) {
        return "only works if client calls /primitive/id/any-number, otherwise Spring will throw an HTTP Status 500 Internal Server Error";
    }

    // Example 07
    // - `@PathVariable Optional<Integer> articleId`
    // - If a client calls /api/articles instead of /api/articles/5, Spring throws a 404 Not Found error.
    // - But if you use Optional<Integer> instead of Integer, Spring will return a 200 OK response with the message "All Articles".
    // - If a client calls /api/articles/5, Spring will return a 200 OK response with the message "Article ID: 5".
    // - This is a better approach than using Integer and checking for null, because it makes it clear that the parameter is optional and avoids potential NullPointerExceptions.
    // - It also allows for more functional programming style, using Optional.map and Optional.orElse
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

    // Example 08
    // - If your path contains dynamic structures or multiple variables that change frequently, you can intercept them into a Map<String, String> without defining explicit parameters:
    // - This is useful when you have a large number of path variables or when the path structure is not known in advance.
    // - The keys of the map will be the names of the path variables, and the values will be the corresponding values from the URL.
    // - This allows you to handle dynamic paths without having to define a method parameter for each possible path variable.
    // - Note: Do not use @PathVariable("category") Map<String, String> pathVars, as Spring will look for the specific path variable named "category" and will not populate the map with other path variables.
    @GetMapping("/metadata/{category}/{type}/{format}")
    public Map<String, String> getMetadata(@PathVariable Map<String, String> pathVars) {
        // pathVars contains keys: "category", "type", "format"
        return pathVars;
    }

    // Example 09
    // - If you make the mistake of naming it `@PathVariable("category") Map<String, String> pathVars`,
    //   Spring will strictly look for the text segment of `{category}` and try to force that word into a Map.
    // - Since it cannot cast a simple String to a dictionary, the DispatcherServlet customs collapse, throwing exactly the `MethodArgumentTypeMismatchException` (HTTP Status 500 Internal Server Error).
    @GetMapping("/category/{category}/{type}/{format}")
    public Map<String, String> getCategory(@PathVariable("category") Map<String, String> pathVars) {
        return pathVars;
    }

    // Example 10
    // - If your path contains a list of values, you can intercept them into a List<String> without defining explicit parameters:
    // - This is useful when you have a variable number of path segments that you want to capture as a list.
    // - The values will be split by commas and stored in the list in the order they appear in the URL.
    // - Note: Do not use @PathVariable("params") List<String> params, as Spring will look for the specific path variable named "params" and will not populate the list with other path variables.
    @GetMapping("/list/strings/{params}")
    public List<String> getListOfStrings(@PathVariable List<String> params) {
        // If URL is: /list/strings/prod,dev,qa
        // params will have: ["prod", "dev", "qa"]
        return params;
    }

    // Example 11
    // - If your path contains a list of integers, you can intercept them into a List<Integer> without defining explicit parameters:
    // - This is useful when you have a variable number of path segments that you want to capture as a list.
    // - The values will be split by commas and stored in the list in the order they appear in the URL.
    // - Note: Do not use @PathVariable("params") List<Integer> params, as Spring will look for the specific path variable named "params" and will not populate the list with other path variables.
    @GetMapping("/list/integers/{params}")
    public List<Integer> getListOfIntegers(@PathVariable List<Integer> params) {
        // If URL is: /list/integers/1,2,3
        // params will have: [1, 2, 3]
        return params;
    }
}
