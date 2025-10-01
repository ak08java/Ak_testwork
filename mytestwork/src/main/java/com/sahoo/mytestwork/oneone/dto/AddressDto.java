package com.sahoo.mytestwork.oneone.dto;

import lombok.Data;

@Data
public class AddressDto {
	 private Long addressId;
    private String street;
    private String city;
    private String state;
    private String country;
    private String postalCode;
    private String landmark;
    private String apartment;
    private String building;
    private String zone;
    private String additionalInfo;
}
