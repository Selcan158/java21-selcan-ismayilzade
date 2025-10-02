package az.developia.ecommers_Selcan.controller;

import az.developia.ecommers_Selcan.dto.UserDTO;
import az.developia.ecommers_Selcan.entity.UserEntity;
import az.developia.ecommers_Selcan.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/admin")
    public UserEntity registerAdmin(@Valid @RequestBody UserDTO dto) {
        return userService.registerAdmin(dto);
    }

    @PostMapping("/customer")
    public UserEntity registerCustomer(@Valid @RequestBody UserDTO dto) {
        return userService.registerCustomer(dto);
    }
}
