package az.developia.ecommers_Selcan.service;

import az.developia.ecommers_Selcan.dto.UserDTO;
import az.developia.ecommers_Selcan.entity.UserEntity;
import az.developia.ecommers_Selcan.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserEntity registerAdmin(UserDTO dto) {
        ensureUsernameIsUnique(dto.getUsername());
        UserEntity user = buildUser(dto, "ADMIN");
        return userRepository.save(user);
    }

    public UserEntity registerCustomer(UserDTO dto) {
        ensureUsernameIsUnique(dto.getUsername());
        UserEntity user = buildUser(dto, "CUSTOMER");
        return userRepository.save(user);
    }


    private void ensureUsernameIsUnique(String username) {
        if (userRepository.existsByUsername(username)) {
            throw new IllegalArgumentException("Bu istifadəçi adı artıq mövcuddur!");
        }
    }

    private UserEntity buildUser(UserDTO dto, String type) {
        UserEntity user = new UserEntity();
        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword());
        user.setEnabled(true);
        user.setType(type);
        return user;
    }
}
