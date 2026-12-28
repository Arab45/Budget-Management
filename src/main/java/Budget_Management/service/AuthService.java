package Budget_Management.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import Budget_Management.dto.Authresponse;
import Budget_Management.dto.RegistrationRequest;
import Budget_Management.entity.User;
import Budget_Management.repository.UserRepository;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public Authresponse register(RegistrationRequest request){
        String email = request.email().trim().toLowerCase();

        if(userRepository.existsByEmail(email)){
            throw new IllegalArgumentException(
                "Email already exists"
            );
        }

        // Hash the password
        String encodedPassword = passwordEncoder.encode(request.password());

        User user = new User(
            request.name(),
            email, 
            request.phoneNumber(),
            request.currency(),
            encodedPassword
        );

        //Save user
        User savedUser = userRepository.save(user);
        return mapToAuthResponse(savedUser);
    }

    @Transactional(
        readOnly = true
    )
    public Authresponse getUserProfile(String email){
        User user = userRepository.findByEmail(email)
        .orElseThrow(() -> 
    new ResponseStatusException(
        HttpStatus.NOT_FOUND,
        "User not found"
    ));

        return mapToAuthResponse(user);
    }

    private Authresponse mapToAuthResponse(User user){
        return new Authresponse(
            user.getId(),
            user.getName(),
            user.getEmail(),
            user.getPhoneNumber(),
            user.getCreatedAt()
        );
    }
}
