package com.sahoo.mytestwork.onetomany.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "Taks_ManyTo_One")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long taskId;

    private String title;
    private String description;
    private String status;
    private LocalDate startedDate;
    private LocalDate endedDate;
    private Integer priority;
    private String assignedTo;
    private Double estimatedHours;
    private Double actualHours;
    private Boolean completed;

    // Bi-directional relation with Project
    @ManyToOne
    @JoinColumn(name = "project_id")
    private Project project;


    // Getters & Setters
}