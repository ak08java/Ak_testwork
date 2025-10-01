package com.sahoo.mytestwork.oneone.dto;

import lombok.Data;

@Data
public class ProfileDto {
	  private Long  profileId;
    private String firstName;
    private String lastName;
    private String bio;
    private String occupation;
    private String company;
    private String website;
    private String linkedin;
    private String twitter;
    private String skills;
    private String hobbies;
    private AddressDto address;
}
