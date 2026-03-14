
package com.examplemini_udemy.mini_udemy_backend.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequestDTO {
    private String name;
    private String email;
    private String password;
    private String role; // STUDENT/INSTRUCTOR/ADMIN
}
