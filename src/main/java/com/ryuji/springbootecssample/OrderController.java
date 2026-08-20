package com.ryuji.springbootecssample;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @PostMapping
    public String createOrder(
            @RequestBody OrderRequest request) {

        return "注文受付：" + request.getProduct();
    }
}