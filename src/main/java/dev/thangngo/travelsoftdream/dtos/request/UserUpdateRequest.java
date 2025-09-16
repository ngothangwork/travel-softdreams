package dev.thangngo.travelsoftdream.dtos.request;

import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserUpdateRequest {

    @Email
    private String email;
    private String name;
    private String avatar;
    private String password;
    private String role;
}
