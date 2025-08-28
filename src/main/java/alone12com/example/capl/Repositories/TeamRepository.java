package alone12com.example.capl.Repositories;

import alone12com.example.capl.Models.Team;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeamRepository extends JpaRepository <Team, Integer> {

    Team findByTeamCreatorId(Integer creatorId);

    Team findByTeamNickName(String teamNickName);
}
