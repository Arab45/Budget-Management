package Budget_Management.repository;

import java.time.LocalDate;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Budget_Management.entity.Budgets;

@Repository
public interface BudgetRepository extends JpaRepository<Budgets, UUID> {
    boolean existsByCategory_IdAndMonth(UUID category_id, LocalDate month);

}
