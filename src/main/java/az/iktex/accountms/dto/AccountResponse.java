package az.iktex.accountms.dto;

import az.iktex.accountms.entity.AccountStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AccountResponse(
        Long id,
        String accountNumber,
        String currency,
        BigDecimal balance,
        AccountStatus status,
        Long userId,
        LocalDateTime createdAt
) {}