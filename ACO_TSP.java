package javacodespractice;


import java.util.*;

public class ACO_TSP {
    static int numCities = 5;
    static int numAnts = 5;
    static int maxIterations = 50;
    static double alpha = 1;
    static double beta = 5;
    static double evaporation = 0.5;
    static double Q = 500;

    static double[][] distance = {
            {0, 2, 9, 10, 7},
            {2, 0, 6, 4, 3},
            {9, 6, 0, 8, 5},
            {10, 4, 8, 0, 6},
            {7, 3, 5, 6, 0}
    };

    static double[][] pheromone = new double[numCities][numCities];
    static Random rand = new Random();

    public static void main(String[] args) {
        for (int i = 0; i < numCities; i++)
            for (int j = 0; j < numCities; j++)
                pheromone[i][j] = 1;

        double bestCost = Double.MAX_VALUE;
        List<Integer> bestTour = null;

        for (int iteration = 0; iteration < maxIterations; iteration++) {
            List<List<Integer>> allTours = new ArrayList<>();
            double[] tourCosts = new double[numAnts];

            for (int k = 0; k < numAnts; k++) {
                List<Integer> tour = buildTour();
                allTours.add(tour);
                tourCosts[k] = calculateCost(tour);
                if (tourCosts[k] < bestCost) {
                    bestCost = tourCosts[k];
                    bestTour = new ArrayList<>(tour);
                }
            }
            updatePheromones(allTours, tourCosts);
        }

        System.out.println("Best path: " + bestTour);
        System.out.println("Best cost: " + bestCost);
    }

    static List<Integer> buildTour() {
        List<Integer> tour = new ArrayList<>();
        boolean[] visited = new boolean[numCities];
        int currentCity = rand.nextInt(numCities);
        tour.add(currentCity);
        visited[currentCity] = true;

        while (tour.size() < numCities) {
            int nextCity = selectNextCity(currentCity, visited);
            tour.add(nextCity);
            visited[nextCity] = true;
            currentCity = nextCity;
        }
        tour.add(tour.get(0));
        return tour;
    }

    static int selectNextCity(int currentCity, boolean[] visited) {
        double[] probabilities = new double[numCities];
        double sum = 0;

        for (int j = 0; j < numCities; j++) {
            if (!visited[j]) {
                probabilities[j] = Math.pow(pheromone[currentCity][j], alpha)
                        * Math.pow(1.0 / distance[currentCity][j], beta);
                sum += probabilities[j];
            }
        }

        double r = rand.nextDouble() * sum;
        double cumulative = 0;
        for (int j = 0; j < numCities; j++) {
            if (!visited[j]) {
                cumulative += probabilities[j];
                if (cumulative >= r) return j;
            }
        }
        return -1;
    }

    static double calculateCost(List<Integer> tour) {
        double cost = 0;
        for (int i = 0; i < tour.size() - 1; i++)
            cost += distance[tour.get(i)][tour.get(i + 1)];
        return cost;
    }

    static void updatePheromones(List<List<Integer>> allTours, double[] tourCosts) {
        for (int i = 0; i < numCities; i++)
            for (int j = 0; j < numCities; j++)
                pheromone[i][j] *= (1 - evaporation);

        for (int k = 0; k < allTours.size(); k++) {
            List<Integer> tour = allTours.get(k);
            double contribution = Q / tourCosts[k];
            for (int i = 0; i < tour.size() - 1; i++) {
                int a = tour.get(i);
                int b = tour.get(i + 1);
                pheromone[a][b] += contribution;
                pheromone[b][a] += contribution;
            }
        }
    }
}
