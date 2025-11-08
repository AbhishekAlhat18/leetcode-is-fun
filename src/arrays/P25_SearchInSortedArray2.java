package arrays;

public class P25_SearchInSortedArray2 {

    private static boolean optimalSearch(int[] nums, int target){
        int n = nums.length;
        int low = 0;
        int high = n-1;
        boolean result = false;
        while(low<=high){
            int mid = low+(high-low)/2;
            if(nums[mid]==target){
                result = true;
                return result;
            }
            if(nums[low]==nums[mid] && nums[mid]==nums[high]){
                low++;
                high--;
                continue;

            }
            if(nums[low]<=nums[mid]){   //left half is sorted
                if(nums[low]<=target && target<=nums[mid]){
                    high  = mid-1;
                }else{
                    low=mid+1;
                }
            }else{                  //right half is sorted
                if(nums[mid]<=target && target<=nums[high]){  //check target is present in right half
                    low = mid+1;
                }else{
                    high = mid-1;
                }
            }
        }
        return result;

    }
    public static void main (String[] args){
        int[] nums = {3,3,2,3,3,3,3};
        boolean ans = optimalSearch(nums,2);
        System.out.println(ans);

    }
}
