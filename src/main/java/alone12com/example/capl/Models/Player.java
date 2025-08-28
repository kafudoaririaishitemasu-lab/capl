package alone12com.example.capl.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity(name = "player")
@Getter
@Setter
@NoArgsConstructor
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer id;
    private String playerPhotoUrl;
    private String playerName;
    private String playerPhone;
    private String playerEmail;
    private String playerPassword;
    private String playerDob;
    private String playerAddress;
    private String playerType;
    private String economyRate;
    private String strikeRate;
    private String highestScore;
    private String totalHalfCentury;
    private String totalFullCentury;
    private String playerAverage;
    private String totalMatches;
    private String totalRuns;
    // List of stats and list of wicket
}
