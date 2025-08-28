package alone12com.example.capl.Services;

import alone12com.example.capl.Models.CreateRequests.PlayerRequest;
import alone12com.example.capl.Models.Player;

import java.util.List;

public interface PlayerService {
    Player createPlayer(PlayerRequest playerRequest);
    Player getPlayerById(Integer playerId);
    List<Player> getListOfPlayer();

}
