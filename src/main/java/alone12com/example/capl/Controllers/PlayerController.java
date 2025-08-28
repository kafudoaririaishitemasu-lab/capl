package alone12com.example.capl.Controllers;

import alone12com.example.capl.Models.CreateRequests.PlayerRequest;
import alone12com.example.capl.Models.Player;
import alone12com.example.capl.Services.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/capl/player")
@CrossOrigin(origins = "*")
public class PlayerController {

    @Autowired
    private PlayerService playerService;

    @PostMapping("/create/player")
    public Player createPlayer(@RequestBody PlayerRequest playerRequest){
        return playerService.createPlayer(playerRequest);
    }
    @GetMapping("/get/player")
    public Player getPlayerById(@RequestParam Integer playerId){
        return playerService.getPlayerById(playerId);
    }

    @GetMapping("listOf/Player")
    public List<Player> getListOfPlayer(){
        return playerService.getListOfPlayer();
    }
}
