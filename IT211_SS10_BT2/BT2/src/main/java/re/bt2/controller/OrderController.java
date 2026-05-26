package re.bt2.controller;

import re.bt2.dto.CreateOrderRequest;
import re.bt2.entity.Order;
import re.bt2.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public Order create(
            @RequestBody CreateOrderRequest request
    ) {

        return orderService.createOrder(request);
    }
}