package com.webtrak.auth.payload;

import com.webtrak.auth.enums.UserType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateUserRequest {
    private String email;
    private String password;
    private UserType userType;
}
