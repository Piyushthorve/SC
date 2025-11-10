package javacodespractice;

public class FuzzyRelationalOperations {
    public static void main(String[] args) {
        double[][] mat1={
                {0.1, 0.4, 0.6},
                {0.5, 0.6, 0.9}
        };
        double[][] mat2={
                {0.8, 0.9, 0.1},
                {0.2, 0.5, 0.4},
                {0.8, 0.7, 0.4}
        };

        int rows=mat1.length;
        int cols=mat2[0].length;
        int common=mat2.length;
        double[][] result=new double[rows][cols];
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                double max=0;
                for(int k=0; k<common; k++){
                    max=Math.max(max, Math.min(mat1[i][k], mat2[k][j]));
                }
                result[i][j]=max;
            }
        }
        System.out.println("Max-Min Composition");
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                System.out.print(result[i][j]+" ");
            }
            System.out.println();
        }
    }
}
