package arrays;

public class P21_BinarySearch {

    private static int bruteSearch(int[] nums, int target){
        int n = nums.length;
        int low  = 0;
        int high = n-1;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(nums[mid] == target ){
                return mid;
            }
            if(nums[mid]<target){
                low  = mid+1;
            }

            if(nums[mid]>target){
                high = mid-1;
            }
        }
        return -1;
    }

    private static int recursiveSearch(int[] nums, int low, int high, int target){

        //Base Case:
        if(low>high){
            return -1;
        }
        int mid = low + (high - low)/2;
        if(nums[mid] == target){
            return mid;
        }
        if(nums[mid]>target){
            return recursiveSearch(nums,low,mid-1,target);
        } else{
            return recursiveSearch(nums, mid + 1, high, target);
        }

    }
    public static void main(String[] args){
        int[] nums = {-1,0,3,5,9,12};
        int n = nums.length;
        int ans  = recursiveSearch(nums,0,n-1,0);
        System.out.println(ans);

    }
}
