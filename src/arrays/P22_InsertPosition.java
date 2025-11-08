package arrays;

public class P22_InsertPosition {

    //Time Complexity : O(log(n))
    private static int optimalInsertPosition(int[] nums, int target){
        //step 1 perform binary search to find target element
        int n = nums.length;
        int low = 0;
        int high = n-1;
        while(low<=high){
            int mid = low + (high-low)/2;
            if(nums[mid] == target){
                return mid;
            }else if(nums[mid]<target){
                low = mid + 1;
            }else {
                high = mid -1;
            }
        }
        //step 2 if target is not found return right position where target should be inserted
        return low;

    }

    public static void main(String[] args) {

        int[] nums = {1,3,5,6};
        int ans  = optimalInsertPosition(nums,2);
        System.out.println(ans);

    }
}
