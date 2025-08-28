package alone12com.example.capl.Services;

import alone12com.example.capl.Models.CreateRequests.TeamRequest;
import alone12com.example.capl.Models.Player;
import alone12com.example.capl.Models.Team;
import alone12com.example.capl.Models.UpdateRequests.UpdateTeamRequest;

import java.util.List;

public interface TeamService {
    Team createTeam(TeamRequest teamRequest);

    Team getTeamById(Integer teamId);

    Team getTeamByCreatorId(Integer creatorId);

    Team updateTeamDetails(UpdateTeamRequest updateTeamRequest);

    List<Player> getListOfPlayers(Integer teamId);

    boolean addPlayerInTeam(Integer teamId, Integer playerId);

    List<Team> getListOfTeam();

    Team deleteTeam(Integer teamId);

    Team getTeamByNickName(String teamNickName);
}
