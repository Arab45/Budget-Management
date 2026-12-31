package Budget_Management.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Budget_Management.entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, UUID> {

}
