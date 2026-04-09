package com.fit.tracker.controller;

import com.fit.tracker.model.dto.WorkoutDTO;
import com.fit.tracker.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RestController
@RequestMapping("/mcp")
public class McpController {
    private final UserService userService;

    public McpController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/workouts")
    public Set<WorkoutDTO> getWorkoutsByUserId(@RequestParam Long idUser) {
        return userService.getWorkoutsByUserId(idUser);
    }
}
