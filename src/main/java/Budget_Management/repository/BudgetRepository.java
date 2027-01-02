package Budget_Management.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Budget_Management.entity.Budgets;

@Repository
public interface BudgetRepository extends JpaRepository<Budgets, UUID> {
    boolean existsByCategory_IdAndMonth(UUID categoryId, LocalDate month);

    boolean existsByCategory_IdAndMonthAndIdNot(
            UUID categoryId, LocalDate month, UUID budgetId);

    List<Budgets> findAllByUser_Id(Long userId);

    Optional<Budgets> findByIdAndUser_Id(UUID budgetId, Long userId);

}
