package alone12com.example.capl.Services.Impl;

import alone12com.example.capl.Models.CreateRequests.TeamRequest;
import alone12com.example.capl.Models.Player;
import alone12com.example.capl.Models.Team;
import alone12com.example.capl.Models.UpdateRequests.UpdateTeamRequest;
import alone12com.example.capl.Repositories.TeamRepository;
import alone12com.example.capl.Services.PlayerService;
import alone12com.example.capl.Services.TeamService;
import alone12com.example.capl.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class TeamServiceImpl implements TeamService {

    @Autowired
    private TeamRepository teamRepository;
    @Autowired
    private PlayerService playerService;
    @Autowired
    private UserService userService;
    @Override
    public Team createTeam(TeamRequest teamRequest) {
        if(userService.getUserByUserId(teamRequest.getTeamCreatorId()) != null){
            Team team = new Team();
            team.setTeamCreatorId(teamRequest.getTeamCreatorId());
            team.setTeamName(teamRequest.getTeamName());
            team.setTeamNickName(teamRequest.getTeamNickName());
            return teamRepository.save(team);
        }
        return null;
    }

    @Override
    public Team getTeamById(Integer teamId) {
        return teamRepository.findById(teamId).orElse(null);
    }

    @Override
    public Team getTeamByCreatorId(Integer creatorId) {
        return teamRepository.findByTeamCreatorId(creatorId);
    }
    @Override
    public Team updateTeamDetails(UpdateTeamRequest updateTeamRequest) {
        Team team = getTeamById(updateTeamRequest.getTeamId());
        if(team != null){
            if(team.getTeamCreatorId().equals(updateTeamRequest.getCreatorId())){
                team.setTeamName(updateTeamRequest.getTeamName());
                team.setTeamNickName(updateTeamRequest.getTeamNickName());
                team.setTeamCoachName(updateTeamRequest.getTeamCoachName());
                team.setTeamCaptainId(updateTeamRequest.getTeamCaptainId());
                team.setTeamProfilePhotoUrl(updateTeamRequest.getTeamProfilePhotoUrl());
                return teamRepository.save(team);
            }
        }
        return null;
    }
    @Override
    public List<Player> getListOfPlayers(Integer teamId) {
        if(getTeamById(teamId) != null){
            return getTeamById(teamId).getPlayerList();
        }
        return Collections.emptyList();
    }

    @Override
    public boolean addPlayerInTeam(Integer teamId, Integer playerId) {
        Team team = getTeamById(teamId);
        if(team != null){
            Player player = playerService.getPlayerById(playerId);
            if(player != null){
                if (team.getPlayerList() == null) {
                    team.setPlayerList(new ArrayList<>());
                }
                team.getPlayerList().add(player);
                teamRepository.save(team);
                return true;
            }
        }
        return false;
    }

    @Override
    public List<Team> getListOfTeam() {
        return teamRepository.findAll();
    }

    @Override
    public Team deleteTeam(Integer teamId) {
        Team team = getTeamById(teamId);
        if(team != null){
          teamRepository.delete(team);
          return new Team();
        }
        return null;
    }

    @Override
    public Team getTeamByNickName(String teamNickName) {
        return teamRepository.findByTeamNickName(teamNickName);
    }
}
