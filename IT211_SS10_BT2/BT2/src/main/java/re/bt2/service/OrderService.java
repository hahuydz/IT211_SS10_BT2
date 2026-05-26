package re.bt2.service;

import re.bt2.dto.CreateOrderRequest;
import re.bt2.entity.Order;
import re.bt2.entity.User;
import re.bt2.repository.OrderRepository;
import re.bt2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public Order createOrder(CreateOrderRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> {
                    log.warn(
                            "Không tìm thấy user với id={}",
                            request.getUserId()
                    );

                    return new RuntimeException("User không tồn tại");
                });

        Order order = new Order(
                null,
                user,
                request.getTotalAmount(),
                "PENDING"
        );

        orderRepository.save(order);

        log.info(
                "Tạo order thành công: orderId={}, userId={}, amount={}",
                order.getId(),
                user.getId(),
                order.getTotalAmount()
        );

        return order;
    }
}