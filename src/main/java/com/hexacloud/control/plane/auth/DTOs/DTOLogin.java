package com.hexacloud.control.plane.auth.DTOs;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class DTOLogin {
    private String email;
    private String password;
}
