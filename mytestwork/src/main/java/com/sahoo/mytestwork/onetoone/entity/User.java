package com.sahoo.mytestwork.onetoone.entity;

import java.time.LocalDate;


import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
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
@Table(name = "useronetoone")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    private String username;
    private String email;
    private String phone;
    private String gender;
    private String password;
    private LocalDate dob;
    private String status;
    private String role;
    private String nationality;

    @OneToOne(cascade = CascadeType.ALL) // Important for auto-save
    @JoinColumn(name = "profile_id")
    private Profile profile;
    

    @OneToOne(cascade = CascadeType.ALL) // Important for auto-save
    @JoinColumn(name = "book_id")
   // @JsonManagedReference
    private BookOneToOne bookOneToOne;
}
