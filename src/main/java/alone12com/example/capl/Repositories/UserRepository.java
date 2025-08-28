package alone12com.example.capl.Repositories;

import alone12com.example.capl.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository <User, Integer> {

    User findByUserPhone(String userPhone);
}
