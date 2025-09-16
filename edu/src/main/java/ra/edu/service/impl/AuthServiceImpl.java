package ra.edu.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ra.edu.model.dto.request.UserLogin;
import ra.edu.model.dto.request.UserRegister;
import ra.edu.model.dto.response.ApiDataResponse;
import ra.edu.model.entity.Role;
import ra.edu.model.entity.User;
import ra.edu.repo.RoleRepository;
import ra.edu.repo.UserRepository;
import ra.edu.service.AuthService;
import ra.edu.service.UserService;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class AuthServiceImpl implements AuthService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserService userService;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private RoleRepository roleRepository;

    public ApiDataResponse<User> register(UserRegister userRegister) {
        User user = new User();
        if (userRepository.findByUsername(userRegister.getUsername()).isPresent()) {
            ApiDataResponse <User> apiDataResponse = new ApiDataResponse<>();
            apiDataResponse.setMessage("Username is already taken!");
            apiDataResponse.setSuccess(false);
            return apiDataResponse;
        }
        user.setUsername(userRegister.getUsername());
        user.setPassword(passwordEncoder.encode(userRegister.getPassword()));
        if (userRepository.findByEmail(userRegister.getEmail()).isPresent()) {
            ApiDataResponse <User> apiDataResponse = new ApiDataResponse<>();
            apiDataResponse.setMessage("Email is already in use!");
            apiDataResponse.setSuccess(false);
            return apiDataResponse;
        }
        user.setEmail(userRegister.getEmail());
        List<String> roles = userService.getRoles();
        Set<Role> roleSet = new HashSet<>();
        for (String role : roles) {
            if (!roleSet.contains(role)) {
                ApiDataResponse<User> apiDataResponse = new ApiDataResponse<>();
                apiDataResponse.setMessage("Invalid role: " + role);
                apiDataResponse.setSuccess(false);
                return apiDataResponse;
            }
            Role roleEntity = (Role) roleRepository.findByRole(role).orElseThrow(()->new RuntimeException("Role not found!"));
            roleSet.add(roleEntity);
        }
        user.setRoles(roleSet);

        ApiDataResponse<User> apiDataResponse = new ApiDataResponse<>();
        apiDataResponse.setMessage("User registered successfully!");
        apiDataResponse.setSuccess(true);
        apiDataResponse.setData(user);
        apiDataResponse.setErrors(null);
        apiDataResponse.setStatus(HttpStatus.CREATED);
        return apiDataResponse;
    }


    public ApiDataResponse<User> login(UserLogin userLogin) {
        User user = userService.findByUsername(userLogin.getUsername());
        ApiDataResponse<User> apiDataResponse = new ApiDataResponse<>();
        if (user == null) {
            apiDataResponse.setMessage("Invalid username/password!");
            apiDataResponse.setSuccess(false);
            return apiDataResponse;
        }
        if (!passwordEncoder.matches(userLogin.getPassword(), user.getPassword())) {
            apiDataResponse.setMessage("Invalid password!");
            apiDataResponse.setSuccess(false);
            return apiDataResponse;
        }
        if(userLogin.getRoles()!=null && userLogin.getRoles().size()>0 && !userLogin.getRoles().isEmpty()){
            Set<String> roleSet = user.getRoles().stream().map(Role::getRole).collect(Collectors.toSet());
            for(String role : userLogin.getRoles()){
                if(!roleSet.contains(role)){
                    apiDataResponse.setMessage("Invalid role: " + role);
                    apiDataResponse.setSuccess(false);
                    return apiDataResponse;
                }
            }
        }
        apiDataResponse.setData(user);
        apiDataResponse.setErrors(null);
        apiDataResponse.setStatus(HttpStatus.OK);
        apiDataResponse.setMessage("User logged in successfully!");
        return apiDataResponse;
    }
}
