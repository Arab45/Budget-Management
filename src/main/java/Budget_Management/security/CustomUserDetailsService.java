package Budget_Management.security;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import Budget_Management.entity.User;
import Budget_Management.repository.UserRepository;


// Registers this class as a Spring bean so Spring Security can use it during authentication.
@Service
public class CustomUserDetailsService implements UserDetailsService {

    // Provides database lookups for application users.
    private final UserRepository userRepository;

    // Spring injects the repository used by this service.
    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Spring Security calls this method when it needs to authenticate a user by email.
    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        // Looks up the account using the submitted email.
        User user = userRepository.findByEmail(email)
            .orElseThrow(() ->
                // Signals an authentication failure when no matching account exists.
                new UsernameNotFoundException("User not found")
            );

        // Maps the database user to the UserDetails object Spring Security understands.
        return org.springframework.security.core.userdetails.User
            // Uses the stored email as the authenticated username.
            .withUsername(user.getEmail())
            // Supplies the stored password hash for Spring Security to verify.
            .password(user.getPassword())
            // Gives every loaded account the standard user role.
            .authorities("ROLE_USER")
            // Builds the completed authentication principal.
            .build();
    }
}


