package az.iktex.accountms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record CreateAccountRequest(
        @NotBlank
        @Pattern(regexp = "AZN|USD|EUR", message = "Valyuta AZN, USD və ya EUR olmalıdır")
        String currency
) {}