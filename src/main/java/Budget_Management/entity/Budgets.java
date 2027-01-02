package Budget_Management.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "budgets")
public class Budgets {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @Column(name = "limit_amount", nullable = false, precision = 12, scale = 2)
    private BigDecimal limit_amount;

    @Column(name = "month", nullable = false)
    private LocalDate month;

    @Column(name = "rollover")
    private boolean rollover = false;

    @Column(name = "createdAt", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    public Budgets() {
    }

    // constructor
    public Budgets(User user, Category category, String source, BigDecimal limit_amount, LocalDate month,
            boolean rollover) {
        this.user = user;
        this.category = category;
        this.limit_amount = limit_amount;
        this.month = month;
        this.rollover = rollover;
    }

    @PrePersist
    public void prePersist() {
        this.createdAt = OffsetDateTime.now();
    }

    public UUID getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public BigDecimal getlimitAmount() {
        return limit_amount;
    }

    public void setlimitAmount(BigDecimal limit_amount) {
        this.limit_amount = limit_amount;
    }

    public LocalDate getMonth() {
        return month;
    }

    public void setMonth(LocalDate month) {
        this.month = month;
    }

    public boolean getRollover() {
        return rollover;
    }

    public void setRollover(boolean rollover) {
        this.rollover = rollover;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }
}
