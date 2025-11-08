package arrays;

import java.util.ArrayList;
import java.util.List;

//This problem has a edge case where if top row and bottom becomes equal
public class P19_SpiralMatrix {

    private static void optimalSprialMatrix(int[][] matrix,List<Integer>ans) {
        int n = matrix.length;
        int m = matrix[0].length;
        int left = 0;
        int top = 0;
        int right = m - 1;
        int bottom = m - 1;


        while (top <= bottom && left <= right) {
            //step 1: Print left to right (top row)
            for (int i = left; i <= right; i++) {
               ans.add(matrix[top][i]);
            }
            top++;

            //step 2: Print top to bottom( rightmost column )
            for (int j = top; j <= bottom; j++) {
                ans.add(matrix[j][right]);
            }
            right--;

            //step 3: Print left to right (bottommost row)
            if (top <= bottom) {
                for (int k = right; k >=left ; k--) {
                    ans.add(matrix[bottom][k]);
                }
             bottom--;
            }


            //Step 4: Print bottom to top  (leftmost column)
            if(left<=right) {
                for (int l = bottom; l >=top; l--) {
                    ans.add(matrix[l][left]);
                }
                left++;
            }

        }


    }
    public static void main(String[] args){
        int[][] matrix = {{1,2,3},{4,5,6},{7,8,9}};
        List<Integer> ans = new ArrayList<>();
        optimalSprialMatrix(matrix,ans);
        System.out.println(ans);




    }
}
