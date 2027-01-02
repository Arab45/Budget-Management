package Budget_Management.repository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import Budget_Management.entity.Income;

public interface IncomeRepository extends JpaRepository<Income, Long> {
        Page<Income> findByUser_Id(Long userId, Pageable pageable);

}
