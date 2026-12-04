package az.iktex.accountms.dto;

public record AuthResponse(
        String accessToken,
        String tokenType,
        long expiresIn
) {}