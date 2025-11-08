package arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class P15_LongestConsecutiveSeq {
    private static void merge(int[] nums, int low,int mid, int high ){
        ArrayList<Integer> temp = new ArrayList<>();
        int left = low;
        int right  = mid+1;
        while(left<=mid && right<=high){
            if(nums[left]<=nums[right]){
                temp.add(nums[left]);
                left++;
            }else{
                temp.add(nums[right]);
                right++;
            }
        }
        while(left<=mid){
            temp.add(nums[left]);
            left++;
        }

        while(right<=high){
            temp.add(nums[right]);
            right++;
        }

        for (int i=low; i<=high; i++){
            nums[i] = temp.get(i-low);
        }
    }
    //Time Complexity : O(nlogn)
    private static void mergeSort(int[] nums, int low, int high){

        if(low>=high) return;
        int mid = (low+high)/2;
        mergeSort(nums,low,mid);  //left half
        mergeSort(nums,mid+1,high); //right half
        merge(nums, low, mid, high);

    }

    //Time Complexity: O(nlogn) + O(n)
    private static int bruteConsecutiveSeq(int[] nums){
        int count = 1;
        int maxCount = 0;
        int n = nums.length;
        if(n==0){
            return 0;
        }
        for(int i=1; i < n; i++){
            if(nums[i] == nums[i-1]){
                continue;
            }
            if(nums[i] - nums[i-1] == 1){
                count++;
            }else{
                maxCount = Math.max(maxCount,count);
                count = 1;
            }
        }
        return Math.max(maxCount,count);

    }

    private static boolean linearSearch(int[] nums, int n , int target){
        for(int i=0; i<n; i++){
            if(nums[i] == target){
                return true;
            }
        }
        return false;

    }

    //Time Complexity

    private static int brute2LongestConsecutive(int[] nums){
        int n = nums.length;
        int maxCount  = 0;
        for(int num: nums){
            int count = 1;
            while(linearSearch(nums, n, num+1)){
                num++;
                count++;
            }
            maxCount = Math.max(maxCount, count);
        }
        return  maxCount;

    }

    /* Time Complexity

      Build HashSet: O(n)
      Outer loop + inner loops (amortized): O(n)
      Total: O(n)
     */
    private static int optimalLongestConsecutive(int[] nums) {
        int maxCount = 0;
        HashSet<Integer> uniqueNums = new HashSet<>();
        for (int num : nums) {
            uniqueNums.add(num);
        }
        for (int num : nums) {
            if (!uniqueNums.contains(num - 1)) {
                int currentNum = num;
                int count = 1;
                while (uniqueNums.contains(currentNum + 1)) {
                    count++;
                    currentNum++;
                }
                maxCount = Math.max(count, maxCount);
            }
        }
        return maxCount;
    }

        public static void main (String[]args){
            int[] nums = {100,4,200,1,3,2};
            int n = nums.length;
            //step 1 : Sort the array
            Arrays.sort(nums);
            System.out.println(Arrays.toString(nums));
            // mergeSort(nums,0,n-1);
            //step 2 : Traverse the array and count consecutive numbers
            // int ans = bruteConsecutiveSeq(nums);
            // int ans = brute2LongestConsecutive(nums);
            int ans  = optimalLongestConsecutive(nums);

            System.out.println(ans);
        }

}
