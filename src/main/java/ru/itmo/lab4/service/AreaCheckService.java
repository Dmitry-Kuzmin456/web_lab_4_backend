package ru.itmo.lab4.service;

import org.springframework.stereotype.Service;

@Service
public class AreaCheckService {
    /**
     * валидация
     * @author Vladlenblch
     */
    public boolean check(double x, double y, double r) {
        if (r <= 0) {
            return false;
        }

        // прямоугольник
        if (x <= 0 && x >= -r && y >= 0 && y <= r / 2) {
            return true;
        }

        // треугольник с вершинами (-r, 0), (0, -r) и (0, 0)
        if (x <= 0 && y <= 0 && (x + y) >= -r) {
            return true;
        }

        // сектор круга радиуса r/2
        if (x >= 0 && y <= 0 && (x * x + y * y) <= Math.pow(r / 2, 2)) {
            return true;
        }

        return false;
    }
}