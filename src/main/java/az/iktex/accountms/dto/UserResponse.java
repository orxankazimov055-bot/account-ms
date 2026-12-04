package az.iktex.accountms.dto;

import az.iktex.accountms.entity.Role;
import java.time.LocalDateTime;

public record UserResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        Role role,
        LocalDateTime createdAt
) {}