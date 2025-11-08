package arrays;

public class P153_MinimumInSortedArray {

    private static int optimalSolution1(int[] nums){
        int n = nums.length;
        int min  = Integer.MAX_VALUE;
        int low = 0;
        int high = n-1;
        while(low<=high){
            int mid  = low +(high-low)/2;

            if(nums[low]<=nums[high]){
                if(nums[low]<min){
                    min = nums[low];
                    break;
                }
            }
            if(nums[low]<=nums[mid]){
                if(nums[low]<min){
                    min = nums[low];
                }
                low = mid+1;
            }else{
                if(nums[mid]<min){
                    min = nums[mid];
                }
                high = mid-1;
            }
        }
        return min;
    }
    public static void main(String[] Args){
        int[] nums = {4,5,6,7,0,1,2};
        int ans = optimalSolution1(nums);
        System.out.println(ans);


    }
}
