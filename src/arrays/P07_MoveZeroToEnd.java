package arrays;

import java.util.Arrays;

public class P07_MoveZeroToEnd {
    //brute force approach
    //Time Complexity = O(n)
    //Space Complexity = O(n)
    private static int[] bruteMoveZeroToEnd(int[] nums){
      int n = nums.length;
      int[] newNums = new int[n];  //space complexity O(n)
      int count = 0;
      for (int i=0; i<n; i++){  //Time Complexity O(n)
          if(nums[i] != 0){
              newNums[count] = nums[i];
              count++;
          }
      }
      return newNums;
    }

    private static int[] optimalMoveZeroToEnd(int[] nums){
        int n = nums.length;
        int currentIndex = 0;
        for(int i=0; i<n; i++){
            if(nums[i] != 0){
                nums[currentIndex] = nums[i];
                if(i!=currentIndex) {
                    nums[i] = 0;
                }
                currentIndex++;
            }
        }
        return nums;
    }

    private static int[] optimal2MoveZeroToEnd(int [] nums){
        int n = nums.length;
        int j = -1;
        int start = 0;
        //find index of 0th element
        while(start<n){
            if(nums[start] == 0){
                j = start;
                break;
            }
            start++;
        }

        //No zero element exists return array
        if(j == -1){
            return nums;
        }

        //Swap index j(0th element) with  index i (non zero element)
        for(int i=j+1; i<n; i++){
            if(nums[i] != 0){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j++;
            }
        }
        return nums;
    }


    public static void main(String[] args){
        int[] nums = {1, 0, 2, 3, 2, 0, 0, 4, 5, 1};
        //int[] ans = optimalMoveZeroToEnd(nums);
        int[] ans = optimal2MoveZeroToEnd(nums);
        System.out.println(Arrays.toString(ans));


    }
}
