package arrays;

public class P162_FindPeakElement {

    private static int bruteFindPeak(int[] nums){

        int n = nums.length;
        //Edges case 1
        if(n==1) return 0;

        //Edge Case 2: If first element is peak
        if(nums[0]>nums[1]) return 0;

        for(int i = 1; i<n-1; i++){
            if(nums[i]>nums[i-1] && nums[i]>nums[i+1]){
                return i;
            }
        }

        //Edge case :
        if(nums[n-1]>nums[n-2]) return n-1;

        return -1;


    }

    private static int optimalFindPeak(int[] nums){
        int n = nums.length;
        int low = 1;
        int high = n-2;
        if(n==1 || nums[0]>nums[1]) return 0;

        if(nums[n-2]<nums[n-1]) return n-1;

        while(low<=high){
            int mid  = low + (high-low)/2;

            //If mid is peak return mid
            if(nums[mid]>nums[mid-1] && nums[mid]>nums[mid+1]) return mid;
            else{
                //if mid is on rising slope ; peak is at right
                if(nums[mid-1]<nums[mid]) low = mid+1;
                else high= mid-1;
            }
        }
        return  -1;
    }

    public static void main(String[] main){
        int[] nums = {1, 2, 3, 1};
        int ans  = optimalFindPeak(nums);
        System.out.println(ans);
        System.out.println("Hi");
    }
}
