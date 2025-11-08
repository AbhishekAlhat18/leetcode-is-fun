package arrays;

import java.util.Arrays;

public class P23_SearchRange {

    private static void findFirst(int[] nums, int length, int[] ans, int target){
       int low = 0;
       int high = length-1;
        int firstPosition = -1;
       while(low<=high){
           int mid = low+(high-low)/2;
           if(nums[mid] == target){
               firstPosition = mid;
               high = mid - 1;  //search left half
           } else if (nums[mid]<target) {
               low = mid+1;

           }else{
               high =mid-1;
           }
       }
       ans[0] = firstPosition;
    }

    private static void findLast(int[] nums, int length, int[] ans, int target){
        int low = 0;
        int high  = length-1;
        int lastPosition = -1;
        while(low<=high){
            int mid  = low +(high-low)/2;
            if(nums[mid] == target){
                lastPosition = mid;
                low  = mid+1;  //search right half
            } else if (nums[mid]<target) {
                low = mid+1;
            } else{
                high = mid-1;
            }
        }
        ans[1] = lastPosition;
    }


    private static int[] optimalSearchRange(int[] nums, int target){
        int[] ans = {-1,-1};
        int n = nums.length;
        findFirst(nums,n,ans,target);
        findLast(nums,n,ans,target);
        return ans;
    }
    public static void main(String[] args){
        int[] nums = {8,8,8,8,8,8};
        int[] ans = optimalSearchRange(nums,8);
        System.out.println(Arrays.toString(ans));

    }
}
