package ra.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.model.dto.request.UserLogin;
import ra.edu.model.dto.request.UserRegister;
import ra.edu.model.dto.response.ApiDataResponse;
import ra.edu.model.entity.User;
import ra.edu.service.AuthService;

import java.net.URI;

@RestController
@RequestMapping("/auths")
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiDataResponse<User>> register(@RequestBody UserRegister userRegister) {
        ApiDataResponse<User> apiDataResponse = authService.register(userRegister);
        return  ResponseEntity.created(URI.create("/users")).body(apiDataResponse);
    }
    @PostMapping("/login")
    public ResponseEntity<ApiDataResponse<User>> login(@RequestBody UserLogin userLogin) {
        ApiDataResponse<User> apiDataResponse = authService.login(userLogin);
        return  ResponseEntity.ok(apiDataResponse);
    }
}
