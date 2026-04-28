package com.hase.cleaning.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UserCreateForm {

    @NotBlank(message = "ユーザー名は必須です")
    @Size(min = 3, max = 20, message = "3〜20文字で入力してください")
    private String username;

    @NotBlank(message = "パスワードは必須です")
    @Size(min = 3, max = 20, message = "3〜20文字で入力してください")
    private String password;

    @Email
    private String email;
    private String clientName;
    
}