package alone12com.example.capl.Models.CreateRequests;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class UserRequest {

    private String userName;
    private String userPhone;
    private String userEmail;
    private String userPassword;
}
