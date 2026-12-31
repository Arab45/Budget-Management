package Budget_Management.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;

public record ExpensesRequest(
    @NotBlank(message = "Amount is required")
    BigDecimal amount,

    @NotBlank(message = "Note is required")
    String note,

    @NotBlank(message = "Description is required")
    String description,

    @NotBlank(message = "Category is required")
    UUID category_id,

    @NotBlank(message = "User ID is required")
    UUID user_id,

    @NotBlank(message = "Payment method is required")
    LocalDate spent_on
) {
}