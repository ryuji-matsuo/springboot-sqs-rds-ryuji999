package com.ryuji.springbootecssample;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderRepository repository;

    public OrderController(OrderRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public String createOrder(@RequestBody OrderRequest request) {

        Order order = new Order();
        order.setProduct(request.getProduct());

        repository.save(order);

        return "注文登録完了";
    }
}