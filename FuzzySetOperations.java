package javacodespractice;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class FuzzySetOperations {
    public static void union(Map<Integer, Double> mpp1, Map<Integer, Double> mpp2){
        Map<Integer, Double> union=new HashMap<>();
        for(Map.Entry<Integer, Double> mp: mpp1.entrySet()){
            int key=mp.getKey();
            double val=mp.getValue();
            if(mpp2.containsKey(key)){
                union.put(key, Math.max(val, mpp2.get(key)));
            }
            else{
                union.put(key, val);
            }
        }
        for(Map.Entry<Integer, Double> mp: mpp2.entrySet()){
            int key=mp.getKey();
            double val=mp.getValue();
            if(!union.containsKey(key)){
                union.put(key, val);
            }
        }
        for(Map.Entry<Integer, Double> mp: union.entrySet()){
            System.out.println("Element: "+mp.getKey()+"    Value: "+mp.getValue());
        }
    }
    public static void intersection(Map<Integer, Double> mpp1, Map<Integer, Double> mpp2){
        Map<Integer, Double> intersection =new HashMap<>();
        for(Map.Entry<Integer, Double> mp: mpp1.entrySet()){
            int key=mp.getKey();
            double val=mp.getValue();
            if(mpp2.containsKey(key)){
                intersection.put(key, Math.min(val, mpp2.get(key)));
            }
            else{
                intersection.put(key, 0.0);
            }
        }
        for(Map.Entry<Integer, Double> mp: mpp2.entrySet()){
            int key=mp.getKey();
            double val=mp.getValue();
            if(!intersection.containsKey(key)){
                intersection.put(key, 0.0);
            }
        }
        for(Map.Entry<Integer, Double> mp: intersection.entrySet()){
            System.out.println("Element: "+mp.getKey()+"    Value: "+mp.getValue());
        }
    }
    public static void complement(Map<Integer, Double> mpp){
        for(Map.Entry<Integer, Double> mp: mpp.entrySet()){
            double val=1-mp.getValue();
            System.out.println("Element: "+mp.getKey()+"    Value: "+ val);
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of elements of fuzzy set 1:");
        int n1=sc.nextInt();
        Map<Integer, Double> mpp1=new HashMap<>();
        for(int i=0; i<n1; i++){
            System.out.println("Enter the number:");
            int number=sc.nextInt();
            System.out.println("Enter the membership value:");
            double value=sc.nextDouble();
            mpp1.put(number, value);
        }

        System.out.println("Enter the number of elements of fuzzy set 1:");
        int n2=sc.nextInt();
        Map<Integer, Double> mpp2=new HashMap<>();
        for(int i=0; i<n2; i++){
            System.out.println("Enter the number:");
            int number=sc.nextInt();
            System.out.println("Enter the membership value:");
            double value=sc.nextDouble();
            mpp2.put(number, value);
        }
        System.out.println("Union");
        union(mpp1, mpp2);
        System.out.println("----------------------------------------------------------");
        System.out.println("Intersection");
        intersection(mpp1, mpp2);
        System.out.println("----------------------------------------------------------");
        System.out.println("Complement of 1st");
        complement(mpp1);
        System.out.println("----------------------------------------------------------");
        System.out.println("Complement of 2nd");
        complement(mpp2);
    }
}
