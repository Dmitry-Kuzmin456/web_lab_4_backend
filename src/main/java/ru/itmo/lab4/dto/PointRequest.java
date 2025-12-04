package ru.itmo.lab4.dto;

import lombok.Data;

import jakarta.validation.constraints.*;

@Data
public class PointRequest {
    @NotNull
    @Min(-3)
    @Max(5)
    private Double x;

    @NotNull
    @Min(-5)
    @Max(3)
    private Double y;

    @NotNull
    @Min(-3)
    @Max(5)
    private Double r;
}