package Budget_Management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Budget_Management.entity.Income;

public interface IncomeRepository extends JpaRepository<Income, Long> {
    
}
