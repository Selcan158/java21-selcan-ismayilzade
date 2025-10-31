package az.developia.ecommers_Selcan.controller;

import az.developia.ecommers_Selcan.dto.UserDTO;
import az.developia.ecommers_Selcan.entity.UserEntity;
import az.developia.ecommers_Selcan.response.ContractResponse;
import az.developia.ecommers_Selcan.response.UserResponse;
import az.developia.ecommers_Selcan.service.UserService;
import jakarta.validation.Valid;

import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/admin")
    public ContractResponse<UserResponse> registerAdmin(@Valid @RequestBody UserDTO dto,BindingResult br) {
    	if(br.hasErrors()) {
    		throw new RuntimeException("");
    	}
    	
    	
        UserEntity entity = userService.registerAdmin(dto);
        UserResponse response = new UserResponse(entity.getId(), entity.getUsername(), entity.getType());
        return ContractResponse.success("Admin registered successfully", response);
    }

    @PostMapping("/customer")
    public ContractResponse<UserResponse> registerCustomer(@Valid @RequestBody UserDTO dto) {
        UserEntity entity = userService.registerCustomer(dto);
        UserResponse response = new UserResponse(entity.getId(), entity.getUsername(), entity.getType());
        return ContractResponse.success("Customer registered successfully", response);
    }
}
