package Budget_Management.repository;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Budget_Management.entity.Expenses;


@Repository
public interface ExpensesRepository extends JpaRepository<Expenses, Long> {

    Page<Expenses> findByUser_Id(Long userId, Pageable pageable);

    Page<Expenses> findByCategory_Id(UUID categoryId, Pageable pageable);

    Page<Expenses> findByUser_IdAndCategory_Id(
        Long userId,
        UUID categoryId,
        Pageable pageable
    );
}

