package alone12com.example.capl.Services;

import alone12com.example.capl.Models.CreateRequests.UserRequest;
import alone12com.example.capl.Models.User;

import java.util.List;

public interface UserService {
    User signUp(UserRequest userRequest);

    User signIn(String userPhone, String userPassword);

    List<User> getListOfUsers();

    User getUserByUserId(Integer userId);
}
