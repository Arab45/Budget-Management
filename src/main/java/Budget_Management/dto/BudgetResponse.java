package Budget_Management.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

public class BudgetResponse {
    private UUID id;
    private UUID category_id;
    private BigDecimal limit_amount;
    private LocalDate month;
    private Boolean rollover;
    private OffsetDateTime createdAt;

    public BudgetResponse() {

    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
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

    public Boolean isRollover() {
        return rollover;
    }

    public void setRollover(Boolean rollover) {
        this.rollover = rollover;
    }

    public OffsetDateTime getCreatedAt(){
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt){
        this.createdAt=createdAt;
    }

    
}
