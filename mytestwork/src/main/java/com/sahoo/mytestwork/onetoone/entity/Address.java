package com.sahoo.mytestwork.onetoone.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "addressonetoone")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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
    private LocalDate dateOfBirth ;
    
    private LocalDate startedDate;
    
    private LocalDate endedDate;
    
    private Double addressPrice;
}
