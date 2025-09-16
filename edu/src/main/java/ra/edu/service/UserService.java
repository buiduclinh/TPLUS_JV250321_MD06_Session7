package ra.edu.service;


import ra.edu.model.entity.User;

import java.util.List;

public interface UserService {
    List<String> getRolesByUserName(String username);
    List<String> getRoles();
    User findByUsername(String username);
}
