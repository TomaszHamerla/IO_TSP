package com.example.io_tsp.model;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class TspState {
    private List<Node> currentRoute;
    private double currentDistance;
    private double bestDistance;
    private double optimalDistance;
    private double errorPercentage;
    private int currentIteration;
    private String instanceName;
}