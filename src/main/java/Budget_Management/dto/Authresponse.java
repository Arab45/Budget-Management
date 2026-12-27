package Budget_Management.dto;

import java.time.LocalDateTime;

public record Authresponse (
    Long id,
    String name,
    String email,
    String phoneNumber,
    LocalDateTime createdAt
) {}
