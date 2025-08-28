package alone12com.example.capl.Services.Impl;

import alone12com.example.capl.Models.CreateRequests.PlayerRequest;
import alone12com.example.capl.Models.Player;
import alone12com.example.capl.Models.Team;
import alone12com.example.capl.Repositories.PlayerRepository;
import alone12com.example.capl.Services.PlayerService;
import alone12com.example.capl.Services.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PlayerServiceImpl implements PlayerService {

    @Autowired
    private PlayerRepository playerRepository;
    @Override
    public Player createPlayer(PlayerRequest playerRequest) {
        Player player = new Player();
        player.setPlayerName(playerRequest.getPlayerName());
        player.setPlayerPhone(playerRequest.getPlayerPhone());
        player.setPlayerEmail(playerRequest.getPlayerEmail());
        player.setPlayerPassword(playerRequest.getPlayerPassword());
        player.setPlayerDob(playerRequest.getPlayerDob());
        player.setPlayerAddress(playerRequest.getPlayerAddress());
        player.setPlayerType(playerRequest.getPlayerType());
        return playerRepository.save(player);
    }
    @Override
    public Player getPlayerById(Integer playerId) {
        return playerRepository.findById(playerId).orElse(null);
    }
    @Override
    public List<Player> getListOfPlayer() {
        return playerRepository.findAll();
    }
}
