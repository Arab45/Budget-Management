package Budget_Management.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import Budget_Management.entity.Expenses;

public interface ExpensesRepository extends JpaRepository<Expenses, Long> {
    
}
