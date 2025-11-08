package arrays;

import java.util.Arrays;

public class P13_MaximumSubArray {

    //brute force
    //Time Complexity: O(n^2)
    private static int[] bruteMaximumSubArray(int[] nums){
        int n = nums.length;
        int start = 0;
        int end  = 0;
        int maxSum = nums[0];

        for(int i=0; i<n; i++){
            int sum  = 0;
            for(int j=i; j<n;j++){
                sum += nums[j];
                if(sum>maxSum){
                    maxSum = sum;
                    start = i;
                    end = j;
                }
            }
        }
        int m = end - start;
        int [] subArray = new int[m+1];
            for(int j = 0; j<m+1; j++){
                subArray[j] = nums[start + j];
                //start++;
            }

        return subArray;

    }

    //Optimal Approach
    private static int optimalApproach(int[] nums){
        int sum = 0;
        int maxSum = nums[0];
        int n = nums.length;
        for(int i=0; i<n; i++){
            sum+=nums[i];

            if(sum>maxSum){
                maxSum = sum;
            }

            if(sum<0){
                sum = 0;
            }
        }
        return maxSum;
    }

    public static void main(String[] args){
        int[] nums = {5,4,-1,7,8 };
        //int [] ans = bruteMaximumSubArray(nums);
       // int ans = bruteMaximumSubArray(nums);
       // System.out.println(ans);
        int ans = optimalApproach(nums);
        System.out.println(ans);

    }
}
