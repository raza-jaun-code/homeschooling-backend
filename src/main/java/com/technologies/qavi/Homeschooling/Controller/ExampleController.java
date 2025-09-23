package com.technologies.qavi.Homeschooling.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExampleController {

    @GetMapping("/welcome")
    public String HelloWorld(){
        return "Hello World";
    }
}
