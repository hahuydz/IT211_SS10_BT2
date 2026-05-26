package re.bt2.service;

import re.bt2.dto.PaymentRequest;
import re.bt2.entity.Order;
import re.bt2.entity.UserAccount;
import re.bt2.repository.OrderRepository;
import re.bt2.repository.UserAccountRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final OrderRepository orderRepository;
    private final UserAccountRepository accountRepository;

    @Transactional
    public String pay(PaymentRequest request) {

        try {

            Order order = orderRepository.findById(request.getOrderId())
                    .orElseThrow(() -> {

                        log.warn(
                                "Không tìm thấy orderId={}",
                                request.getOrderId()
                        );

                        return new RuntimeException("Order không tồn tại");
                    });

            if (!order.getUser().getId().equals(request.getUserId())) {

                log.warn(
                        "User không sở hữu order: userId={}, orderId={}",
                        request.getUserId(),
                        request.getOrderId()
                );

                return "Order không thuộc user";
            }

            if ("PAID".equals(order.getStatus())) {

                log.warn(
                        "Order đã thanh toán: orderId={}",
                        order.getId()
                );

                return "Order đã PAID";
            }

            UserAccount account = accountRepository
                    .findByUserId(request.getUserId())
                    .orElseThrow(() -> {

                        log.warn(
                                "Không tìm thấy tài khoản userId={}",
                                request.getUserId()
                        );

                        return new RuntimeException("Không tìm thấy account");
                    });

            if (account.getBalance() < request.getAmount()) {

                log.warn(
                        "Không đủ tiền: userId={}, balance={}, amount={}",
                        request.getUserId(),
                        account.getBalance(),
                        request.getAmount()
                );

                return "Không đủ tiền";
            }

            if (request.getAmount() == 9999) {

                throw new RuntimeException("Đứt kết nối DB");
            }

            account.setBalance(
                    account.getBalance() - request.getAmount()
            );

            order.setStatus("PAID");

            accountRepository.save(account);

            orderRepository.save(order);

            log.info(
                    "Thanh toán thành công: orderId={}, userId={}, amount={}",
                    order.getId(),
                    request.getUserId(),
                    request.getAmount()
            );

            return "Thanh toán thành công";

        } catch (Exception e) {

            log.error(
                    "Lỗi hệ thống khi thanh toán orderId={}",
                    request.getOrderId(),
                    e
            );

            throw e;
        }
    }
}