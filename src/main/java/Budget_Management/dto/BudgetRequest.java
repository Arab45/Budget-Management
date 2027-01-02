package Budget_Management.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public class BudgetRequest {

    @NotNull(message = "Category ID is required")
    private UUID category_id;

    @NotNull(message = "Budget limit is required")
    @DecimalMin(value = "0.01", message = "Budget limit must be greater than zero")
    private BigDecimal limit_amount;

    @NotNull(message = "month is required")
    private LocalDate month;

    private Boolean rollover = false;

    public BudgetRequest() {

    }

    public UUID getCategoryId() {
        return category_id;
    }

    public void setCategoryId(UUID category_id) {
        this.category_id = category_id;
    }

    public BigDecimal getLimitAmount() {
        return limit_amount;
    }

    public void setLimitAmount(BigDecimal limit_amount) {
        this.limit_amount = limit_amount;
    }

    public LocalDate getMonth() {
        return month;
    }

    public void setMonth(LocalDate month) {
        this.month = month;
    }

    public Boolean getRollover() {
        return rollover;
    }

    public void setRollover(Boolean rollover) {
        this.rollover = rollover;
    }

}
