package example.ee.bcs.cinemaback.pub.controller.auth;

import example.ee.bcs.cinemaback.pub.utils.JwtUtil;
import example.ee.bcs.cinemaback.pub.utils.LoginResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.Data;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    private final AuthenticationManager authenticationManager;

    public AuthController(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/api/login")
    @Operation(summary = "Login. Returns jwt token",
            description = """
                    Searches the system for a user by username and password.
                    If no match is found, an error with error code 403 (FORBIDDEN) is thrown.""")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "OK"),
            @ApiResponse(responseCode = "403", description = "Invalid username or password")})
    public LoginResponse login(@RequestBody AuthRequest authRequest) {
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
        );
        LoginResponse loginResponse = new LoginResponse();
        loginResponse.setToken(JwtUtil.generateToken(authRequest.getUsername()));
        return loginResponse;
    }
}

@Data
class AuthRequest {
    private String username;
    private String password;
    // Getters and setters
}
