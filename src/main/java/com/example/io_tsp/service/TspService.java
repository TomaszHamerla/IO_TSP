package com.example.io_tsp.service;

import com.example.io_tsp.model.Node;
import com.example.io_tsp.model.TspState;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;

@Service
public class TspService {

    private List<Node> nodes = new ArrayList<>();
    private List<Node> bestRoute;
    private List<Node> currentRoute;

    private double bestDistance = Double.MAX_VALUE;
    private double optimalDistance = 1.0;
    private int iteration = 0;
    private String currentInstance = "Brak";
    private final Random random = new Random();

    public void loadInstance(String filename, double knownOptimum) {
        this.nodes = new ArrayList<>();
        this.optimalDistance = knownOptimum;
        this.currentInstance = filename;
        this.iteration = 0;

        try (BufferedReader br = new BufferedReader(new InputStreamReader(
                Objects.requireNonNull(getClass().getResourceAsStream("/" + filename))))) {
            String line;
            boolean readData = false;
            while ((line = br.readLine()) != null) {
                if (line.trim().equals("EOF")) break;
                if (readData) {
                    String[] parts = line.trim().split("\\s+");
                    nodes.add(new Node(Integer.parseInt(parts[0]), Double.parseDouble(parts[1]), Double.parseDouble(parts[2])));
                }
                if (line.contains("NODE_COORD_SECTION")) {
                    readData = true;
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Błąd podczas ładowania pliku TSPlib: " + filename, e);
        }

        this.currentRoute = new ArrayList<>(nodes);
        Collections.shuffle(this.currentRoute);
        this.bestRoute = new ArrayList<>(this.currentRoute);
        this.bestDistance = calculateTotalDistance(this.bestRoute);
    }

    public TspState step(int steps) {
        for (int i = 0; i < steps; i++) {
            iteration++;
            List<Node> newRoute = new ArrayList<>(currentRoute);

            int operator = random.nextInt(4);
            switch (operator) {
                case 0 -> applySwap(newRoute);
                case 1 -> applyReverse(newRoute);
                case 2 -> applyInsert(newRoute);
                case 3 -> applyScramble(newRoute);
            }

            double newDistance = calculateTotalDistance(newRoute);

            if (newDistance < calculateTotalDistance(currentRoute)) {
                currentRoute = newRoute;
                if (newDistance < bestDistance) {
                    bestDistance = newDistance;
                    bestRoute = new ArrayList<>(newRoute);
                }
            }
        }

        double errorPercentage = ((bestDistance - optimalDistance) / optimalDistance) * 100.0;

        return TspState.builder()
                .currentRoute(bestRoute)
                .bestDistance(bestDistance)
                .currentDistance(calculateTotalDistance(currentRoute))
                .optimalDistance(optimalDistance)
                .errorPercentage(errorPercentage)
                .currentIteration(iteration)
                .instanceName(currentInstance)
                .build();
    }

    // ================= OPERATORY ZMIANY TRASY (Minimum 4) =================

    // 1. Swap - Zamiana dwóch miast miejscami
    private void applySwap(List<Node> route) {
        int idx1 = random.nextInt(route.size());
        int idx2 = random.nextInt(route.size());
        Collections.swap(route, idx1, idx2);
    }

    // 2. Reverse (2-Opt move) - Odwrócenie kolejności na fragmencie trasy
    private void applyReverse(List<Node> route) {
        int idx1 = random.nextInt(route.size());
        int idx2 = random.nextInt(route.size());
        if (idx1 > idx2) { int temp = idx1; idx1 = idx2; idx2 = temp; }
        Collections.reverse(route.subList(idx1, idx2 + 1));
    }

    // 3. Insert - Przeniesienie miasta w inne miejsce
    private void applyInsert(List<Node> route) {
        int src = random.nextInt(route.size());
        int dest = random.nextInt(route.size());
        Node node = route.remove(src);
        route.add(dest, node);
    }

    // 4. Scramble - Losowe przemieszanie fragmentu trasy
    private void applyScramble(List<Node> route) {
        int idx1 = random.nextInt(route.size());
        int idx2 = random.nextInt(route.size());
        if (idx1 > idx2) { int temp = idx1; idx1 = idx2; idx2 = temp; }
        Collections.shuffle(route.subList(idx1, idx2 + 1));
    }

    private double calculateTotalDistance(List<Node> route) {
        double dist = 0;
        for (int i = 0; i < route.size() - 1; i++) {
            dist += distance(route.get(i), route.get(i+1));
        }
        dist += distance(route.get(route.size()-1), route.get(0));
        return dist;
    }

    private double distance(Node n1, Node n2) {
        return Math.sqrt(Math.pow(n1.x() - n2.x(), 2) + Math.pow(n1.y() - n2.y(), 2));
    }
}
