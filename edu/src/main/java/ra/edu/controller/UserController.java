package ra.edu.controller;


import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/users")
@PreAuthorize("hasRole('USER')")
public class UserController {
    public String user() {
        return "user";
    }
}
