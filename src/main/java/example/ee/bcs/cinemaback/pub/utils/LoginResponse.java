package example.ee.bcs.cinemaback.pub.utils;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
public class LoginResponse implements Serializable {
    @Size(max = 255)
    @NotNull
    private Integer userId;
    @Size(max = 255)
    @NotNull
    private String roleName;
    private String token;
    private String refreshToken;

}
