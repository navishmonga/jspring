package com.ecomm.assignment.product;m

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

    @GetMapping("/health")
    public String healthCheck(){
        return "App is running properly and the health status is excellent";
    }
}
