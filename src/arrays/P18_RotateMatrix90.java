package arrays;

import java.util.Arrays;

public class P18_RotateMatrix90 {

    //Time Complexity  = O(n*m+) + O(n*m)
    //Space Complexity = O(n*m)
    private static void bruteRotateMatrix90(int[][] matrix){
        int n = matrix.length;
        int m =   matrix[0].length;
        int[][] newMatrix = new int[n][m];  //Space Complexity :  O(n*m)
        int col = m-1;
        for(int i=0; i<n;i++){             //Time Complexity  = O(n*m)
            for(int j=0; j<m; j++){
                newMatrix[j][col] =  matrix[i][j];
            }
            col--;

        }

        //copy back
        //Time Complexity  = O(n*m)
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
               matrix[i][j] = newMatrix[i][j];
            }
        }

    }

    //Time Complexity = O(n*m) + O(n*m)
    //Space Complexity + O(1)
    private static void betterRotateMatrix90(int[][] matrix){
        int n = matrix.length;
        int m = matrix[0].length;

        //Step 1: Take transpose of matrix;
        //Time Complexity = O(n*m)
        for(int i=0; i<n-1; i++){
            for(int j=i+1; j<n; j++){
              int temp = matrix[i][j];
              matrix[i][j] = matrix[j][i];
              matrix[j][i] = temp;
            }
        }

        //Step 2: reverse each row
        //Time Complexity = O(n*m)
        for(int i=0; i<n; i++){
            int low = 0;
            int high = m-1;
            while(low<high){
                int temp  = matrix[i][low];
                matrix[i][low] = matrix[i][high];
                matrix[i][high] = temp;
                low++;
                high--;
            }
        }


    }


    public static void main(String[] args){
        //int[][] matrix = {{5,1,9,11}, {2,4,8,10},{13,3,6,7},{15,14,12,16}};
        int[][] matrix = {{1,2,3}, {4,5,6}, {7,8,9}};
        //bruteRotateMatrix90(matrix);
        betterRotateMatrix90(matrix);
        for(int[] row: matrix){
            System.out.println(Arrays.toString(row));
        }

    }
}
