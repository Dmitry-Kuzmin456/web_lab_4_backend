package ru.itmo.lab4.service;

import org.springframework.stereotype.Service;

@Service
public class AreaCheckService {
    // ВАЖНО: Подставьте логику для варианта 478!
    // Обычно это комбинация прямоугольника, треугольника и сектора круга.
    // Пример ниже - заглушка.
    public boolean check(double x, double y, double r) {
        if (r < 0) return false; // Радиус должен быть неотрицательным для проверки

        // 1 четверть (например, Прямоугольник)
        if (x >= 0 && y >= 0 && x <= r && y <= r / 2) return true;

        // 2 четверть (например, Треугольник)
        if (x <= 0 && y >= 0 && y <= x + r) return true;

        // 3 четверть (например, Пусто)
        if (x <= 0 && y <= 0) return false;

        // 4 четверть (например, Сектор круга)
        if (x >= 0 && y <= 0 && (x * x + y * y <= (r / 2) * (r / 2))) return true;

        return false;
    }
}