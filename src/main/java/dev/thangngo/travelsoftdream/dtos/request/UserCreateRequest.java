package dev.thangngo.travelsoftdream.dtos.request;

import jakarta.validation.constraints.Email;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserCreateRequest {

    @NonNull
    @Email
    private String email;

    @NonNull
    private String password;

    @NonNull
    private String name;

    private String avatar;
}
