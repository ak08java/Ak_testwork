package com.sahoo.mytestwork.onetoone.entity;


import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "booksonetoone")
public class BookOneToOne{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookId;

    private String title;
    private String author;
    private String isbn;
  @Column(name="published_Year")
    private LocalDate publishedYear;
    private double price;
    private String category;
    private String publisher;
    private String language;
  
    private LocalDate startDate;

    private LocalDate endDate;
}