package Budget_Management.entity;

import java.beans.BeanProperty;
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
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "notifications")
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user_id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "budget_id", nullable = false)
    private Budgets budget_id;

    @NotNull
    @Column(nullable = false)
    private Short threshold;

    @Column(name = "message", length = 255)
    private String message;

    @Column(name = "readAt")
    private OffsetDateTime readAt;

    @Column(name = "createdAt")
    private OffsetDateTime createdAt;

    public Notification() {

    }

    // constructor
    public Notification(User user_id, Budgets budget_id, short threshold, String message) {
        this.user_id = user_id;
        this.budget_id = budget_id;
        this.threshold = threshold;
        this.message = message;

    }

    @PrePersist
    public void onCreate(){
        this.createdAt = OffsetDateTime.now();


        if(threshold == null || ( threshold !=80 &&threshold != 100)){
            throw new IllegalArgumentException(
                "Threshold must either be 80 or 100"
            );
        };
    }

     

      // Getters and Setters

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public User getUser() {
        return user_id;
    }

    public void setUser(User user_id) {
        this.user_id = user_id;
    }

    public Budgets getBudget() {
        return budget_id;
    }

    public void setBudget(Budgets budget_id) {
        this.budget_id = budget_id;
    }

    public Short getThreshold() {
        return threshold;
    }

    public void setThreshold(Short threshold) {
        this.threshold = threshold;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public OffsetDateTime getReadAt() {
        return readAt;
    }

    public void setReadAt(OffsetDateTime readAt) {
        this.readAt = readAt;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

}
