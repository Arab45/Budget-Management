package Budget_Management.user.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Budget_Management.user.entity.User;

@Repository
public interface UserRepository  extends JpaRepository<User, Long>  {
    boolean existsByEmail(String email);
}
