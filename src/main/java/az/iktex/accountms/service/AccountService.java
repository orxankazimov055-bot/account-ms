package az.iktex.accountms.service;

import az.iktex.accountms.dto.AccountResponse;
import az.iktex.accountms.dto.CreateAccountRequest;
import az.iktex.accountms.entity.Account;
import az.iktex.accountms.entity.AccountStatus;
import az.iktex.accountms.entity.User;
import az.iktex.accountms.exception.ResourceNotFoundException;
import az.iktex.accountms.repository.AccountRepository;
import az.iktex.accountms.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;
    private final SecureRandom random = new SecureRandom();

    @Transactional
    public AccountResponse createAccount(String email, CreateAccountRequest request) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("İstifadəçi tapılmadı: " + email));

        Account account = Account.builder()
                .accountNumber(generateUniqueAccountNumber())
                .currency(request.currency())
                .balance(BigDecimal.ZERO)
                .status(AccountStatus.ACTIVE)
                .user(user)
                .build();

        return toResponse(accountRepository.save(account));
    }

    @Transactional(readOnly = true)
    public List<AccountResponse> getMyAccounts(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("İstifadəçi tapılmadı: " + email));
        return accountRepository.findAllByUserId(user.getId()).stream()
                .map(AccountService::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public AccountResponse getByAccountNumber(String accountNumber) {
        Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Hesab tapılmadı: " + accountNumber));
        return toResponse(account);
    }

    private String generateUniqueAccountNumber() {
        String candidate;
        do {
            StringBuilder sb = new StringBuilder("AZ");
            for (int i = 0; i < 16; i++) {
                sb.append(random.nextInt(10));
            }
            candidate = sb.toString();
        } while (accountRepository.existsByAccountNumber(candidate));
        return candidate;
    }

    public static AccountResponse toResponse(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getAccountNumber(),
                account.getCurrency(),
                account.getBalance(),
                account.getStatus(),
                account.getUser().getId(),
                account.getCreatedAt()
        );
    }
}
