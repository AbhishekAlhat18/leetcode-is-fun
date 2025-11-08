package arrays;

import java.util.HashMap;

public class P20_SubarraySum {

    //Time Complexity: O(n^2)
    //Space Complexity: O(1)
    private static int betterSubarraySum(int[] nums, int target){
        int subArrayCount = 0;
        int n = nums.length;
        for(int i=0; i<n; i++ ){
            int sum  = 0;
            for(int j=i; j<n; j++){
                sum  = sum + nums[j];

                if(sum == target){
                    subArrayCount+=1;
                }
            }

        }
        return subArrayCount;

    }



    //optimal solution
    private static int optimalSubarraySum(int[] nums, int k){

        int n = nums.length;
        int count = 0;
        int prefixSum = 0;
        HashMap<Integer, Integer> prefixSumFreq = new HashMap<Integer, Integer>();
        prefixSumFreq.put(prefixSum,1);
        //Step 1: calculate prefix sum
        for(int i = 0; i<n; i++){
            //Add current element to prefix sum
            prefixSum  = prefixSum + nums[i];
            //Calculate prefixSum-k
            int remainingSum = prefixSum - k;
            if(prefixSumFreq.containsKey(remainingSum)) {
                int value = prefixSumFreq.get(remainingSum);
                count = count + value;
            }
            if(prefixSumFreq.containsKey(prefixSum)){
                    int prefixSumValue = prefixSumFreq.get(prefixSum);
                    prefixSumValue++;
                    prefixSumFreq.put(prefixSum, prefixSumValue);
            }else{
                    prefixSumFreq.put(prefixSum, 1);
            }

        }
        return count;

    }
    public static void main(String[] args) {
    int[] nums = {1,1,1};
    int ans  = optimalSubarraySum(nums,2);
    System.out.println(ans);
    }
}
