package re.bt2.service;

import re.bt2.dto.CreateAccountRequest;
import re.bt2.entity.User;
import re.bt2.entity.UserAccount;
import re.bt2.repository.UserAccountRepository;
import re.bt2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountService {

    private final UserRepository userRepository;
    private final UserAccountRepository accountRepository;

    public UserAccount createAccount(CreateAccountRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> {
                    log.warn(
                            "Không tìm thấy user với id={}",
                            request.getUserId()
                    );

                    return new RuntimeException("User không tồn tại");
                });

        UserAccount account = new UserAccount(
                null,
                user,
                request.getBalance()
        );

        accountRepository.save(account);

        log.info(
                "Tạo tài khoản thành công cho userId={}, balance={}",
                user.getId(),
                account.getBalance()
        );

        return account;
    }
}