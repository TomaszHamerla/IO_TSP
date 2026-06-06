package com.example.io_tsp.controller;

import com.example.io_tsp.model.TspState;
import com.example.io_tsp.service.TspService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tsp")
@RequiredArgsConstructor
public class TspController {

    private final TspService tspService;

    @PostMapping("/init/{instanceName}")
    public void initInstance(@PathVariable String instanceName, @RequestParam double optimum) {
        tspService.loadInstance(instanceName + ".tsp", optimum);
    }

    @GetMapping("/step")
    public TspState step(@RequestParam(defaultValue = "100") int steps) {
        return tspService.step(steps);
    }
}
