package ru.itmo.lab4.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import ru.itmo.lab4.dto.PointRequest;
import ru.itmo.lab4.model.Point;
import ru.itmo.lab4.model.User;
import ru.itmo.lab4.repository.PointRepository;
import ru.itmo.lab4.repository.UserRepository;
import ru.itmo.lab4.service.AreaCheckService;

import jakarta.validation.Valid;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/points")
@CrossOrigin
@RequiredArgsConstructor
public class PointController {

    private final PointRepository pointRepository;
    private final UserRepository userRepository;
    private final AreaCheckService areaCheckService;

    @GetMapping
    public List<Point> getPoints(@AuthenticationPrincipal UserDetails userDetails) {
        User user = userRepository.findByUsername(userDetails.getUsername()).get();
        return pointRepository.findByUser(user);
    }

    @PostMapping
    public Point addPoint(@RequestBody @Valid PointRequest request,
                          @AuthenticationPrincipal UserDetails userDetails) {
        long startTime = System.nanoTime();

        User user = userRepository.findByUsername(userDetails.getUsername()).get();

        boolean isHit = areaCheckService.check(request.getX(), request.getY(), request.getR());

        Point point = new Point();
        point.setX(request.getX());
        point.setY(request.getY());
        point.setR(request.getR());
        point.setResult(isHit);
        point.setExecutedAt(LocalDateTime.now());
        point.setExecutionTime(System.nanoTime() - startTime);
        point.setUser(user);

        return pointRepository.save(point);
    }
}