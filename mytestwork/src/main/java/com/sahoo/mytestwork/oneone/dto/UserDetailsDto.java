package com.sahoo.mytestwork.oneone.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class UserDetailsDto {
    private Long userId;
    private String username;
    private String email;
    private LocalDate bookStartDate;
    private LocalDate bookEndDate;
    private Long bookId;
    private Double bookPrice;
    private LocalDate publishedYear;
    private Long profileId;
    private String city;
    private Long addressId;
    private String postalCode;
    private LocalDate addressStartedDate;
    private LocalDate addressEndedDate;
    private Double addressPrice;
  
}
