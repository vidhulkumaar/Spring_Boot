package com.spring.demo;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("linkedin")
public class tracker {

    @GetMapping("home")
    String trackerId()
    {
        return "HOME PAGE";
    }

    @GetMapping("profile/{name}")
    String feed(@PathVariable String name){
        return "PROFILE: "+name;
    }

    @GetMapping("login")
    String login(@RequestParam String user,@RequestParam String pass)
    {
        return "user: "+user+"  pass: "+pass;
    }

    @PostMapping("createacc")
    String create(@RequestBody String body)
    {
        return body;
    }

//    @GetMapping – Maps an HTTP GET request to a controller method.
//    @PathVariable – Retrieves a value from the URL path.
//    @RequestParam – Retrieves a value from the query parameters in the URL.
//    @RequestBody – Binds the HTTP request body (usually JSON) to a Java object.
//    @RestController – Marks a class as a REST API controller that returns data (JSON/XML) directly.
//    @RequestMapping – Defines the base URL path and/or HTTP request mapping for a controller or method.
}
