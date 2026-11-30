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
package rafael.alcocer.caldera.spring.boot.request.param.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
public class RequestParamController {

    // Example 01
    // URI: /users?name=Alice
    @GetMapping("/users")
    public String getUserByName(@RequestParam String name) {
        return "Hello, " + name; // Returns Hello, Alice
    }

    // Example 03
    // URI: /search?q=Spring
    @GetMapping("/search")
    public String search(@RequestParam("q") String searchTerm) {
        return "Searching for: " + searchTerm;
    }

    // Example 04
    // URI: /items
    // URi: /items?category=electronics
    @GetMapping("/items")
    public String getItems(@RequestParam(required=false) String category) {
        return "Category: " + (category != null ? category : "All");
    }

    // Example 05
    // URI: /products (defaults to page 0)
    // URI: /products?page=0
    @GetMapping("/products")
    public String getProducts(@RequestParam(defaultValue = "0") int page) {
        return "Viewing page: " + page;
    }

    // Example 06
    // URI: /sortby (defaults Generic)
    // URI: /sortby?brand
    @GetMapping("/sortby")
    public String sortBy(@RequestParam Optional<String> brand) {
        return "Brand name: " + brand.orElse("Generic");
    }

    // Example 07
    // URI: /filter?country=mx&state=cdmx&cp=13000
    // URI: /filter
    @GetMapping("/filter")
    public Map<String, String> getAllParams(@RequestParam Map<String, String> allParams) {
        return allParams; // Contains everything passed in the query string
    }

    // Example 08
    // URI: /categories?sports=football&technology=ai&music=rock
    // URI: /categories
    @GetMapping("/categories")
    public Map<String, String> getCategories(@RequestParam("categories") Map<String, String> requestParams) {
        return requestParams;
    }

    // Example 09
    // URI: /tags?names=tech,news
    // URI: /tags?names=tech&names=news
    // URI: /tags
    @GetMapping("/tags")
    public List<String> getTags(@RequestParam List<String> names) {
        return names;
    }
}
