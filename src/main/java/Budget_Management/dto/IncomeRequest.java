package Budget_Management.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;

public record IncomeRequest (
    @NotNull(message = "Amount is required")
    BigDecimal amount,

    @NotNull(message = "Source is required")
    String source,

    @NotNull(message = "User ID is required")
    Long user_id,

    @NotNull(message = "Received on is required")
    String received_on  
){}
