package com.calculator.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    @Autowired
    Services s;
    @GetMapping("/get")
    String ControlDb()
    {
        s.serviceDb();
        return "From controller";
    }
}
