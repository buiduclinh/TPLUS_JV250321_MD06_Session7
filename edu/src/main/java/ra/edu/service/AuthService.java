package ra.edu.service;


import ra.edu.model.dto.request.UserLogin;
import ra.edu.model.dto.request.UserRegister;
import ra.edu.model.dto.response.ApiDataResponse;
import ra.edu.model.entity.User;

public interface AuthService {
    ApiDataResponse<User> register(UserRegister userRegister);
    ApiDataResponse<User> login(UserLogin userLogin);
}
