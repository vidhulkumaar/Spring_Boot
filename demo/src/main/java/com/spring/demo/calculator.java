package com.spring.demo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("calculator")
public class calculator {
    @GetMapping("/add")
    int add(@RequestParam int a, @RequestParam int b)
    {
        return a+b;
    }
    @GetMapping("/multi")
    int multi(@RequestParam int a, @RequestParam int b)
    {
        return a*b;
    }
    @GetMapping("/sub")
    int sub(@RequestParam int a, @RequestParam int b)
    {
        return a-b;
    }
    @GetMapping("/div")
    int div(@RequestParam int a, @RequestParam int b)
    {
        return a/b;
    }
}
