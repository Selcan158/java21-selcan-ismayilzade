package az.developia.ecommers_Selcan.service;

import az.developia.ecommers_Selcan.dto.UserDTO;
import az.developia.ecommers_Selcan.entity.AuthorityEntity;
import az.developia.ecommers_Selcan.entity.UserEntity;
import az.developia.ecommers_Selcan.repository.AuthorityRepository;
import az.developia.ecommers_Selcan.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final AuthorityRepository authorityRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       AuthorityRepository authorityRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.authorityRepository = authorityRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserEntity registerAdmin(UserDTO dto) {
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("Username already exists!");
        }

        UserEntity user = new UserEntity();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setEnabled(true);
        user.setType("ADMIN");

        UserEntity savedUser = userRepository.save(user);

        addAuthority(savedUser, "ROLE_ADD_PRODUCT");
        addAuthority(savedUser, "ROLE_UPDATE_PRODUCT");
        addAuthority(savedUser, "ROLE_DELETE_PRODUCT");
        addAuthority(savedUser, "ROLE_GET_PRODUCT_LIST");
        addAuthority(savedUser, "ROLE_GET_PRODUCT");
        addAuthority(savedUser, "ROLE_SEARCH_PRODUCT");
        addAuthority(savedUser, "ROLE_VIEW_ORDERS");
        addAuthority(savedUser, "ROLE_MANAGE_CUSTOMERS");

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

        addAuthority(savedUser, "ROLE_GET_PRODUCT_LIST");
        addAuthority(savedUser, "ROLE_GET_PRODUCT");
        addAuthority(savedUser, "ROLE_SEARCH_PRODUCT");
        addAuthority(savedUser, "ROLE_ADD_TO_BASKET");
        addAuthority(savedUser, "ROLE_MAKE_ORDER");
        addAuthority(savedUser, "ROLE_VIEW_OWN_ORDERS");

        return savedUser;
    }

    private void addAuthority(UserEntity user, String role) {
        AuthorityEntity a = new AuthorityEntity();
        a.setUsername(user.getUsername()); 
        a.setAuthority(role);
        a.setUser(user);                    
        authorityRepository.save(a);
    }

    public UserEntity findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}
