package ru.itmo.lab4.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "points")
@Data
public class Point {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double x;
    private double y;
    private double r;
    private boolean result;
    private LocalDateTime executedAt;
    private long executionTime;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}