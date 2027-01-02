package Budget_Management.controller;

import java.util.Map;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
// import org.springframework.security.core.context.SecurityContext;
// import org.springframework.security.core.context.SecurityContextHolder;
// import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.jwt.Jwt;
// import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import Budget_Management.dto.AuthTokenResponse;
import Budget_Management.dto.Authresponse;
import Budget_Management.dto.LoginRequest;
import Budget_Management.dto.RegistrationRequest;
import Budget_Management.security.JwtService;
import Budget_Management.service.AuthService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final AuthenticationManager authenticationManager;
    // private final SecurityContextRepository securityContextRepository;
    private final JwtService jwtService;

    public AuthController(
        AuthService authService,
        AuthenticationManager authenticationManager,
        // SecurityContextRepository securityContextRepository,
        JwtService jwtService
    ) {
        this.authService = authService;
        this.authenticationManager = authenticationManager;
        // this.securityContextRepository = securityContextRepository;
        this.jwtService = jwtService;
    }

    // REGISTER
    @PostMapping("/register")
    public ResponseEntity<Authresponse> register(
        @Valid @RequestBody RegistrationRequest request
    ) {

        Authresponse response = authService.register(request);

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(response);
    }

    // LOGIN

@PostMapping("/login")
public ResponseEntity<AuthTokenResponse> login(
        @Valid @RequestBody LoginRequest request) {

    try {

        Authentication authentication =
            authenticationManager.authenticate(
                UsernamePasswordAuthenticationToken.unauthenticated(
                    request.email(),
                    request.password()
                )
            );

        String accessToken = jwtService.generateToken(authentication);

        AuthTokenResponse response = new AuthTokenResponse(
            accessToken,
            "Bearer"
        );

        return ResponseEntity.ok(response);

    } catch (AuthenticationException exception) {

        throw new ResponseStatusException(
            HttpStatus.UNAUTHORIZED,
            "Invalid email or password"
        );
    }
}

    // GET AUTHENTICATED USER
@GetMapping("/me")
public ResponseEntity<?> getCurrentUser(
        @AuthenticationPrincipal Jwt jwt) {

    String email = jwt.getSubject();

    return ResponseEntity.ok(
        authService.getUserProfile(email)
    );
}
    // GET CSRF TOKEN
    @GetMapping("/csrf")
    public ResponseEntity<Map<String, String>> csrf(CsrfToken csrfToken) {

        return ResponseEntity.ok(
            Map.of(
                "token", csrfToken.getToken(),
                "headerName", csrfToken.getHeaderName()
            )
        );
    }
}
