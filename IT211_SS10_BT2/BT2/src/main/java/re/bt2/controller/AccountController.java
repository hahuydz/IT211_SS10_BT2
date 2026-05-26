package re.bt2.controller;

import re.bt2.dto.CreateAccountRequest;
import re.bt2.entity.UserAccount;
import re.bt2.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public UserAccount create(
            @RequestBody CreateAccountRequest request
    ) {

        return accountService.createAccount(request);
    }
}
