package Budget_Management.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import jakarta.validation.constraints.NotNull;

public record IncomeRequest (
    @NotNull(message = "User ID is required")
    UUID user_id,

    @NotNull(message = "Amount is required")
    BigDecimal amount,

    @NotNull(message = "Source is required")
    String source,

    @NotNull(message = "Received on is required")
    LocalDate received_on  
){}
