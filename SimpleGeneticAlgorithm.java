package javacodespractice;

import java.util.*;

public class SimpleGeneticAlgorithm {

    static int POP_SIZE = 6;       // number of chromosomes
    static int CHROMO_LENGTH = 5;  // bits per chromosome
    static double CROSS_RATE = 0.7;
    static double MUTATION_RATE = 0.1;
    static double INVERSION_RATE = 0.2;
    static int MAX_GENERATIONS = 20;

    static Random rand = new Random();

    public static void main(String[] args) {
        List<String> population = initializePopulation();

        for (int generation = 1; generation <= MAX_GENERATIONS; generation++) {
            System.out.println("\n=== Generation " + generation + " ===");

            // Step 1: Evaluation
            double[] fitness = evaluatePopulation(population);

            // Step 2: Selection
            List<String> selected = selection(population, fitness);

            // Step 3: Crossover
            List<String> crossed = crossover(selected);

            // Step 4: Mutation
            List<String> mutated = mutation(crossed);

            // Step 5: Inversion
            List<String> inverted = inversion(mutated);

            // Step 6: Replace old population
            population = inverted;

            // Check convergence (optional)
            String best = getBest(population);
            int x = decode(best);
            double f = fitnessFunction(x);
            System.out.println("Best chromosome: " + best + " | x = " + x + " | f(x) = " + f);
        }
    }

    // Step 1: Initialization
    static List<String> initializePopulation() {
        List<String> pop = new ArrayList<>();
        for (int i = 0; i < POP_SIZE; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < CHROMO_LENGTH; j++)
                sb.append(rand.nextBoolean() ? "1" : "0");
            pop.add(sb.toString());
        }
        System.out.println("Initial Population: " + pop);
        return pop;
    }

    // Step 2: Evaluation (Fitness Function)
    static double[] evaluatePopulation(List<String> population) {
        double[] fitness = new double[population.size()];
        System.out.println("Evaluation:");
        for (int i = 0; i < population.size(); i++) {
            int x = decode(population.get(i));
            fitness[i] = fitnessFunction(x);
            System.out.println(population.get(i) + " -> x=" + x + ", f(x)=" + fitness[i]);
        }
        return fitness;
    }

    static double fitnessFunction(int x) {
        return x * x; // maximize x^2
    }

    // Encoding: binary to decimal
    static int decode(String chromo) {
        return Integer.parseInt(chromo, 2);
    }

    // Step 3: Selection (Roulette Wheel)
    static List<String> selection(List<String> population, double[] fitness) {
        List<String> selected = new ArrayList<>();
        double totalFitness = Arrays.stream(fitness).sum();

        for (int i = 0; i < POP_SIZE; i++) {
            double randPoint = rand.nextDouble() * totalFitness;
            double cumulative = 0;
            for (int j = 0; j < POP_SIZE; j++) {
                cumulative += fitness[j];
                if (cumulative >= randPoint) {
                    selected.add(population.get(j));
                    break;
                }
            }
        }
        System.out.println("After Selection: " + selected);
        return selected;
    }

    // Step 4: Crossover (Single Point)
    static List<String> crossover(List<String> population) {
        List<String> newPop = new ArrayList<>(population);
        for (int i = 0; i < POP_SIZE - 1; i += 2) {
            if (rand.nextDouble() < CROSS_RATE) {
                int point = rand.nextInt(CHROMO_LENGTH - 1) + 1;
                String p1 = population.get(i);
                String p2 = population.get(i + 1);

                String child1 = p1.substring(0, point) + p2.substring(point);
                String child2 = p2.substring(0, point) + p1.substring(point);

                newPop.set(i, child1);
                newPop.set(i + 1, child2);
                System.out.println("Crossover between " + p1 + " & " + p2 + " at " + point);
            }
        }
        System.out.println("After Crossover: " + newPop);
        return newPop;
    }

    // Step 5: Mutation
    static List<String> mutation(List<String> population) {
        List<String> mutated = new ArrayList<>();
        for (String chromo : population) {
            StringBuilder sb = new StringBuilder(chromo);
            for (int i = 0; i < CHROMO_LENGTH; i++) {
                if (rand.nextDouble() < MUTATION_RATE) {
                    sb.setCharAt(i, sb.charAt(i) == '0' ? '1' : '0');
                }
            }
            mutated.add(sb.toString());
        }
        System.out.println("After Mutation: " + mutated);
        return mutated;
    }

    // Step 6: Inversion
    static List<String> inversion(List<String> population) {
        List<String> inverted = new ArrayList<>();
        for (String chromo : population) {
            if (rand.nextDouble() < INVERSION_RATE) {
                int start = rand.nextInt(CHROMO_LENGTH - 2);
                int end = start + rand.nextInt(CHROMO_LENGTH - start);
                StringBuilder sb = new StringBuilder(chromo);
                String sub = sb.substring(start, end + 1);
                String reversed = new StringBuilder(sub).reverse().toString();
                sb.replace(start, end + 1, reversed);
                inverted.add(sb.toString());
                System.out.println("Inversion on " + chromo + " between " + start + " and " + end);
            } else inverted.add(chromo);
        }
        System.out.println("After Inversion: " + inverted);
        return inverted;
    }

    // Get best chromosome
    static String getBest(List<String> population) {
        String best = population.get(0);
        double bestFitness = fitnessFunction(decode(best));
        for (String c : population) {
            double f = fitnessFunction(decode(c));
            if (f > bestFitness) {
                best = c;
                bestFitness = f;
            }
        }
        return best;
    }
}

