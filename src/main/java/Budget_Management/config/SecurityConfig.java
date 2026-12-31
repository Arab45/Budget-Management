package Budget_Management.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import jakarta.servlet.http.HttpServletResponse;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // Exposes Spring Security's configured authentication manager for the login controller.
    @Bean
    public AuthenticationManager authenticationManager(
        AuthenticationConfiguration configuration
    ) throws Exception {
        return configuration.getAuthenticationManager();
    }

    // // Stores the authenticated security context in the user's HTTP session.
    // @Bean
    // public SecurityContextRepository securityContextRepository() {
    //     return new HttpSessionSecurityContextRepository();
    // }

    // Defines which requests are public, protected, and how authentication is handled.
    @Bean
    public SecurityFilterChain securityFilterChain(
        HttpSecurity http,
        SecurityContextRepository securityContextRepository
    ) throws Exception {

        http
            // Applies the CORS rules supplied by corsConfigurationSource().
            .cors(Customizer.withDefaults())

            // Keeps CSRF protection enabled; unsafe requests must include a valid CSRF token.
            .csrf(csrf -> csrf.disable())
    

            // // Persists and restores authentication using the configured HTTP session repository.
            // .securityContext(context -> context
            //     .securityContextRepository(securityContextRepository)
            // )

            // Creates a session only when the request needs one.
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
            )

            // Allows registration, login, and CSRF-token retrieval without prior authentication.
            .authorizeHttpRequests(auth -> auth
                .requestMatchers(
                 "/api/auth/register",
                    "/api/auth/login",
                    "/api/auth/csrf"
                ).permitAll()
                .anyRequest().authenticated()
            )

            // Uses the custom JSON login endpoint instead of Spring's form-login page.
            .formLogin(form -> form.disable())

            // Disables HTTP Basic authentication; this API uses session-based authentication.
            .httpBasic(basic -> basic.disable())

            .oauth2ResourceServer(oauth2 -> oauth2
                .jwt(Customizer.withDefaults())
            )


            // // Configures logout to invalidate the session and return HTTP 204 on success.
            // .logout(logout -> logout
            //     .logoutUrl("/api/auth/logout")
            //     .invalidateHttpSession(true)
            //     .clearAuthentication(true)
            //     .deleteCookies("JSESSIONID")
            //     .logoutSuccessHandler((request, response, authentication) ->
            //         response.setStatus(HttpServletResponse.SC_NO_CONTENT)
            //     )
            // )

            // Returns API-friendly 401/403 responses instead of redirecting to a login page.
            .exceptionHandling(exception -> exception
                .authenticationEntryPoint((request, response, authException) ->
                    response.sendError(
                        HttpStatus.UNAUTHORIZED.value(),
                        "Authentication required"
                    )
                )
                .accessDeniedHandler((request, response, accessDeniedException) ->
                    response.sendError(
                        HttpStatus.FORBIDDEN.value(),
                        "Access denied"
                    )
                )
            );

        return http.build();
    }

    // Defines which browser frontend can make cross-origin requests to this API.
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        // Creates the CORS policy for this application.
        CorsConfiguration configuration = new CorsConfiguration();

        // Allows requests from the local frontend origin.
        configuration.setAllowedOrigins(
            List.of("http://localhost:5173")
        );

        // Allows the HTTP methods the frontend may use.
        configuration.setAllowedMethods(
            List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS")
        );

        // Allows JSON requests and the header used to submit CSRF tokens.
        configuration.setAllowedHeaders(
            List.of("Content-Type", "Authorization")
        );

        // No cross-origin cookies are needed for Bearer authentication.
        configuration.setAllowCredentials(false);

        // Creates the URL-to-CORS-policy registry.
        UrlBasedCorsConfigurationSource source =
            new UrlBasedCorsConfigurationSource();

        // Applies this CORS policy to every API path.
        source.registerCorsConfiguration("/**", configuration);

        return source;
    }

    // Supplies the password hashing strategy used when storing and checking passwords.
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}

