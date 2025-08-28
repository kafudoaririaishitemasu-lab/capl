package alone12com.example.capl.Controllers;

import alone12com.example.capl.Models.CreateRequests.TeamRequest;
import alone12com.example.capl.Models.Player;
import alone12com.example.capl.Models.Team;
import alone12com.example.capl.Models.UpdateRequests.UpdateTeamRequest;
import alone12com.example.capl.Services.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/capl/team")
@CrossOrigin(origins = "*")
public class TeamController {

    @Autowired
    private TeamService teamService;

    @PostMapping("/create/Team")
    public Team createTeam(@RequestBody TeamRequest teamRequest){
        return teamService.createTeam(teamRequest);
    }

    @GetMapping("/getTeamById")
    public Team getTeamById(@RequestParam Integer teamId){
        return teamService.getTeamById(teamId);
    }

    @GetMapping("/getTeamBy/creatorId")
    public Team getTeamByCreatorId(@RequestParam Integer creatorId){
        return teamService.getTeamByCreatorId(creatorId);
    }

    @PutMapping("/update/team")
    public Team updateTeamDetails(@RequestBody UpdateTeamRequest updateTeamRequest){
        return teamService.updateTeamDetails(updateTeamRequest);
    }
    @GetMapping("/list/ofPlayers")
    public List<Player> getListOfPlayers(@RequestParam Integer teamId){
        return teamService.getListOfPlayers(teamId);
    }
    @PutMapping("/add/player")
    public boolean addPlayerInTeam(@RequestParam Integer teamId, Integer playerId){
        return teamService.addPlayerInTeam(teamId, playerId);
    }
    @GetMapping("/listOf/Teams")
    public List<Team> getListOfTeam(){
        return teamService.getListOfTeam();
    }

    @DeleteMapping("/delete/team")
    public Team deleteTeam(@RequestParam Integer teamId){
        return teamService.deleteTeam(teamId);

    }
    @GetMapping("/getTeam/ByNickName")
    public Team getTeamByNickName(@RequestParam String teamNickName){
        return teamService.getTeamByNickName(teamNickName);
    }

}
