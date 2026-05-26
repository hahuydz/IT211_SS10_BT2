package re.bt2.dto;

import lombok.Data;

@Data
public class CreateAccountRequest {

    private Long userId;

    private Double balance;
}