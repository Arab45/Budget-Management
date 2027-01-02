package Budget_Management.dto;

public record AuthTokenResponse (
    String accessToken,
    String tokenType
){}
