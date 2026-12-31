package Budget_Management.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import Budget_Management.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, UUID> {
    
}
