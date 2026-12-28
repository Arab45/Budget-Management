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

// Marks this class as the application's authentication-related business service.
@Service
public class AuthService {

    // Provides database operations for user accounts.
    private final UserRepository userRepository;

    // Hashes user passwords before they are stored.
    private final PasswordEncoder passwordEncoder;

    // Spring injects the database repository and password encoder.
    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Runs registration as a transaction so its database operations succeed or roll back together.
    @Transactional
    public Authresponse register(RegistrationRequest request){
        // Normalizes the email so equivalent casing or surrounding spaces do not create duplicate accounts.
        String email = request.email().trim().toLowerCase();

        // Rejects registration when this normalized email is already in use.
        if(userRepository.existsByEmail(email)){
            throw new IllegalArgumentException(
                "Email already exists"
            );
        }

        // Stores a one-way password hash instead of the original password.
        String encodedPassword = passwordEncoder.encode(request.password());

        // Creates a user entity from the validated registration details and hashed password.
        User user = new User(
            request.name(),
            email, 
            request.phoneNumber(),
            request.currency(),
            encodedPassword
        );

        // Persists the new account and returns the saved entity, including database-generated values.
        User savedUser = userRepository.save(user);
        // Converts the entity to the response DTO rather than returning the entity directly.
        return mapToAuthResponse(savedUser);
    }

    // Marks profile retrieval as read-only because it does not modify database data.
    @Transactional(
        readOnly = true
    )
    public Authresponse getUserProfile(String email){
        // Finds the account by email or returns an HTTP 404 response if it does not exist.
        User user = userRepository.findByEmail(email)
        .orElseThrow(() -> 
    new ResponseStatusException(
        HttpStatus.NOT_FOUND,
        "User not found"
    ));

        // Returns only the profile fields exposed by the API.
        return mapToAuthResponse(user);
    }

    // Builds the public authentication/profile response from a user entity.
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
