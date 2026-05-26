package re.bt2.dto;
import lombok.Data;
@Data
public class PaymentRequest {
    private Long userId;

    private Long orderId;

    private Double amount;
}
