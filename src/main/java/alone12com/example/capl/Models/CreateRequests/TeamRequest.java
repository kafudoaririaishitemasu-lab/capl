package alone12com.example.capl.Models.CreateRequests;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class TeamRequest {
    private Integer teamCreatorId;
    private String teamName;
    private String teamNickName;
}
