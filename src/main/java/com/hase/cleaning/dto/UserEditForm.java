package com.hase.cleaning.dto;

import jakarta.validation.constraints.Email;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UserEditForm {

	private String username;
    private String password;

    @Email
    private String email;
    private String clientName;
}