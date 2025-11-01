package az.developia.ecommers_Selcan.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import az.developia.ecommers_Selcan.config.CustomException;
import az.developia.ecommers_Selcan.dto.UserDTO;
import az.developia.ecommers_Selcan.entity.AuthorityEntity;
import az.developia.ecommers_Selcan.entity.UserEntity;
import az.developia.ecommers_Selcan.repository.AuthorityRepository;
import az.developia.ecommers_Selcan.repository.UserRepository;
import az.developia.ecommers_Selcan.security.AuthorityList;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final AuthorityRepository authorityRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, AuthorityRepository authorityRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.authorityRepository = authorityRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserEntity registerAdmin(UserDTO dto) {
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new CustomException("Bu istifadeci artiq var", "username exists", "conflict", HttpStatus.CONFLICT.value());
        }

        UserEntity user = new UserEntity();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setEnabled(true);
        user.setType("ADMIN");

        UserEntity savedUser = userRepository.save(user);

        AuthorityList.ADMIN_AUTHORITIES.forEach(role -> addAuthority(savedUser, role));

        return savedUser;
    }

    @Transactional
    public UserEntity registerCustomer(UserDTO dto) {
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("Username already exists!");
        }

        UserEntity user = new UserEntity();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setEnabled(true);
        user.setType("CUSTOMER");

        UserEntity savedUser = userRepository.save(user);

        AuthorityList.CUSTOMER_AUTHORITIES.forEach(role -> addAuthority(savedUser, role));

        return savedUser;
    }

    private void addAuthority(UserEntity user, String role) {
        AuthorityEntity authority = new AuthorityEntity();
        authority.setUser(user);
        authority.setUsername(user.getUsername());
        authority.setAuthority(role);
        authorityRepository.save(authority);
    }

    public String username() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }
}
