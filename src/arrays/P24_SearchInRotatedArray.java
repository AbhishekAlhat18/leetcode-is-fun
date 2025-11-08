package arrays;

public class P24_SearchInRotatedArray {

    //Time Complexity : O(log(n))
    //Space Complexity: O(1)
    private static int optimalSearch(int[] nums, int target){
        int low = 0;
        int high = nums.length-1;
        //step 1: find mid
        while(low<=high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target){
                return mid;
            }
            //step 2 : check which half
            if(nums[low]<=nums[mid]){  //If left is sorted
                //step 3: check if target is present in left half
                if(nums[low]<=target && target<=nums[mid]){
                    high  = mid -1;
                }else{
                    low = mid+1;
                }

                //step 3: if right is sorted
            }else{
                if(nums[mid]<=target && target<=nums[high]){
                    low  = mid + 1;
                }else{
                    high  = mid -1;
                }
            }
        }
        return -1;

    }
    public static void main(String[] args){
        int[] nums = {4,5,6,7,0,1,2};
        int ans  = optimalSearch(nums,0);
        System.out.println(ans);

    }
}
