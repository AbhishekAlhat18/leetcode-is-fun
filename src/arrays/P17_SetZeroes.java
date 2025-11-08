package arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class P17_SetZeroes {

    private static void bruteSetZeros(int[][] matrix){
        int m = matrix.length;
        int n = matrix[0].length;


        //Space Complexity: O(m) + O(n)
        //Time Complexity: O(m*n)+ O(m*n)
        boolean[] row = new boolean[m];
        boolean [] column = new boolean[n];

        //Alternate to boolean we can use set(for uniqueness) to store index and then later mark those as zero
        Set<Integer> intRow = new HashSet<>();
        Set<Integer> intColumn  = new HashSet<>();


        //Time complexity  = O(m*n)
        for(int i = 0; i<m; i++){  //row index
            for(int j = 0; j<matrix[i].length; j++){ //Column index within the entire matrix.
                if(matrix[i][j] == 0){
                    intRow.add(i);
                    intColumn.add(j);
                }
            }
        }

        for(int i = 0; i<m; i++){      //Time complexity  = O(m*n)
            for(int j = 0; j<n; j++){
                if(intRow.contains(i) || intColumn.contains(j)){
                    matrix[i][j] = 0;
                }
            }
        }
    }

    private static void markRow(int[][] matrix, int rowIndex){
        int rowLength = matrix[0].length;
        for(int j = 0; j<rowLength; j++){
            if(matrix[rowIndex][j] != 0){
                matrix[rowIndex][j] = -1;
            }
        }

    }

    private static void markColumn(int[][] matrix, int columnIndex){
        int n = matrix.length;
        for(int i=0; i<n; i++){
            if(matrix[i][columnIndex] != 0){
                matrix[i][columnIndex]  = -1;
            }
        }
    }

    //brute 2
    //Time Complexity  = O(n*m)+O(n+m)+O(n*m)
    private static void brute2SetZeroes(int[][] matrix){


        //Step 1: Find row and column containing zero and mark all non-zero elements as -1(This is assuming matric does not contain negative elements)
        int m = matrix.length;
        int n = matrix[0].length;

        for(int i = 0; i<m; i++){          //Time Complexity O(n*m)
            for (int j = 0; j<n; j++){
                if(matrix[i][j] == 0){
                    markRow(matrix, i);    //Time Complexity O(n+m)
                    markColumn(matrix,j);
                }
            }
        }

        for(int i = 0; i<m; i++){         //Time Complexity O(n*m)
            for(int j = 0; j<n; j++){
                if(matrix[i][j] == -1){
                    matrix[i][j] = 0;
                }
            }
        }

    }
    /*
     [0, 0, 0, 0]
     [0, 4, 5, 0]
     [0, 3, 1, 0]
     */
    public static void main(String[] args) {
        int[][] matrix = {{1,0,1}, {0,1,1},{0,1,0}};
        //bruteSetZeros(matrix);
        bruteSetZeros(matrix);
        for(int[] rows: matrix){
            System.out.println(Arrays.toString(rows));
        }


    }
}