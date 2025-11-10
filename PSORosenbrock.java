package javacodespractice;

import java.util.Random;

class Particle{
    double[] position;
    double[] velocity;
    double[] bestPosition;
    double bestValue;
    Random rand=new Random();

    public Particle(int dim, int minBound, int maxBound){
        position=new double[dim];
        velocity=new double[dim];
        bestPosition=new double[dim];

        for(int i=0; i<dim; i++){
            position[i]=minBound- (maxBound-minBound)* rand.nextDouble();
            velocity[i]= (rand.nextDouble()-0.5)*(maxBound-minBound)/2;
            bestPosition[i]=position[i];
        }
        bestValue=value(position);


    }
    public static double value(double[] position){
        double x=position[0];
        double y=position[1];

        return Math.pow(1-x, 2) + 100*Math.pow(y-x, 2);
    }
}
public class PSORosenbrock {
    static int swarm_size=30;
    static int iter=1000;
    static int minBound=-5;
    static int maxbound=5;
    static int dim=2;

    static double w=0.7;
    static double c1=1.5;
    static double c2=1.5;

    public static void main(String[] args) {
        Random rand=new Random();
        Particle[] swarm=new Particle[swarm_size];
        for(int i=0; i<swarm_size; i++){
            swarm[i]=new Particle(dim, minBound, maxbound);
        }
        double[] gBestPosition=new double[dim];
        double gBestValue=Double.MAX_VALUE;
        for(Particle p: swarm){
            if(p.bestValue<gBestValue){
                gBestPosition=p.position.clone();
                gBestValue=p.bestValue;
            }
        }
        double r1=rand.nextDouble();
        double r2= rand.nextDouble();

        for(int i=0; i<iter; i++){
            for(Particle p: swarm){
                for(int j=0; j<dim; j++){
                    p.velocity[j]=w*p.velocity[j]+ c1*r1*(p.bestPosition[j]-p.position[j]) + c2*r2*(gBestPosition[j]-p.position[j]);
                    p.position[j]+=p.velocity[j];
                    if (p.position[j] < minBound) p.position[j] = minBound;
                    if (p.position[j] > maxbound) p.position[j] = maxbound;
                }
                double value=Particle.value(p.position);
                if(value<p.bestValue){
                    p.bestPosition=p.position.clone();
                    p.bestValue=value;
                }
                if(value<gBestValue){
                    gBestValue=value;
                    gBestPosition=p.position.clone();
                }
            }
            if (iter % 100 == 0) {
                System.out.printf("Iter %d: Best value = %.6f at (%.4f, %.4f)%n",
                        iter, gBestValue, gBestPosition[0], gBestPosition[1]);
            }
        }
        System.out.printf("Final Best: f(%.4f, %.4f) = %.6f%n",
                gBestPosition[0], gBestPosition[1], gBestValue);
    }
}