package arrays;/*
Given an integer array nums, rotate the array to the right by k steps, where k is non-negative.

Example 1:

Input: nums = [1,2,3,4,5,6,7], k = 3
Output: [5,6,7,1,2,3,4]
Explanation:
rotate 1 steps to the right: [7,1,2,3,4,5,6]
rotate 2 steps to the right: [6,7,1,2,3,4,5]
rotate 3 steps to the right: [5,6,7,1,2,3,4]
Example 2:

Input: nums = [-1,-100,3,99], k = 2
Output: [3,99,-1,-100]
Explanation:
rotate 1 steps to the right: [99,-1,-100,3]
rotate 2 steps to the right: [3,99,-1,-100]


Constraints:

1 <= nums.length <= 105
-231 <= nums[i] <= 231 - 1
0 <= k <= 105


Follow up:

Try to come up with as many solutions as you can. There are at least three different ways to solve this problem.
Could you do it in-place with O(1) extra space?
 */

import java.util.Arrays;

public class P05_RightRotateArray {

    //Brute Force approach 1 Right Rotate
    //Time Complexity = O(N^2)
    //Space Complexity  = O(1) (As no additional data structure is used)
    private static int[] bruteRightRotate(int[] nums, int k){
        int n = nums.length;

        //O(N^2)
        for(int i=0; i < k; i++){
            int temp = nums[n-1];  //store the last element always
            for(int j = n-1; j>0; j--){
                nums[j] = nums[j-1];
            }
            nums[0] = temp;
        }

        return nums;
    }

    //Brute Force approach 1 Left Rotate
    private static int[] bruteLeftRotate(int[]nums, int k){
        int n  = nums.length;
        for (int i = 0; i<k; i++){
            int temp = nums[0];   //store the first element always
            for(int j = 1; j<n; j++){
                nums[j-1] = nums[j];
            }
            nums[n-1] = temp;
        }
        return nums;
    }


    //Brute Force Approach 2 Right Rotate
    private static int[] brute2RightRotate(int[] nums, int k){
        int n  = nums.length;
        int [] newNums = new int[n];  //Space complexity is O(n)
        for (int i = 0; i < n; i++){  //Time complexity is O(n)
            int newIndex = (i + k)%n;
            newNums[newIndex] = nums[i];
        }


        return  newNums;
    }

    //Brute Force Approach 2 Left Rotate
    private static int[] brute2LeftRotate(int[] nums, int k){
        int n = nums.length;
        int[] newNums = new int[n];
        for (int i=0; i<n; i++){
            int newIndex  = (i - k + n)%n;
            newNums[newIndex] = nums[i];
        }
        return newNums;

    }



    //optimal approach
    //Time Complexity = O(N)
    //Space Complexity  = O(1)
    private static int[] optimalRightRotate(int[] nums, int k){

        int n = nums.length;
        int mid  = n/2;
//        for (int i  = 0; i<mid; i++){
//            int start = i;
//            int end  = n-1-i;
//            int temp = nums[start];
//            nums[start] = nums[end];
//            nums[end] = temp;
//        }

        //step 1: reverse array
        reverse(nums,0,n-1);
        //step 2: reverse first k elements
        reverse(nums,0,k-1);
        //step 3: reverse remaining elements(n-K)
        reverse(nums,k,n-1);
        return nums;

    }

    private static void reverse(int[] nums, int start, int end){
        while(start<end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
    }


    //optimal Approach Left Rotate
   private static int[] optimalLeftRotate(int[] nums, int k){
        int n  = nums.length;
       //step 1: reverse first k elements
       reverse(nums, 0,k-1);
       //step 2 : reverse last n-k elements
       reverse(nums,k,n-1);
       //step 3: reverse whole array;
       reverse(nums, 0, n-1);

       return  nums;

   }



    public static void main(String[] args){
        int[] nums = {1,24,0,-4,5,19,7,8}; //-4,5,19,7,8,1,24,0
        //int[] ans = bruteRightRotate(nums,2);
        //int[] ans = bruteLeftRotate(nums,2);
        //int[] ans = brute2LeftRotate(nums,2);
        //int[] ans = brute2RightRotate(nums,2);
        //int[] ans = optimalRightRotate(nums,2);
        int[] ans = optimalLeftRotate(nums,3);
        System.out.println(Arrays.toString(ans));

    }
}
