package com.sahoo.mytestwork.oneone.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class UserDto {
	   private Long userId;
    private String username;
    private String email;
    private String phone;
    private String gender;
   // private String password;
    private LocalDate dob;
    private String status;
    private String role;
    private String nationality;
    private ProfileDto profile;
}
