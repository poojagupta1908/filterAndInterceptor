package com.example.customannotationAOP;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
@MyCustomAnnotation
public class OrderController {

    @GetMapping("/create")
    public String createOrder() {
        return "Order Created";
    }

    @GetMapping("/view")
    public String viewOrder() {
        return "Order Viewed";
    }

    @GetMapping("/delete")
    @MyCustomAnnotation
    public String deleteOrder() {
        return "Order Deleted";
    }

}
