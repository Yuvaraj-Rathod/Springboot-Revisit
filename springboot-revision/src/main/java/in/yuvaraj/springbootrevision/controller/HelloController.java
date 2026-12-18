package in.yuvaraj.springbootrevision.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    
    @GetMapping("/api/hello")
    public String sayHello(){
        return "Hello! hurray! Alas! Spring boot is working";
    }
}
