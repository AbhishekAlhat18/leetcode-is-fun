package arrays;


public class P540_SingleElementInArray {

    private static int optimalSingleNonDuplicate(int[] nums){
        int n = nums.length;
        int low  = 1;
        int high = n-2;
        //Edge case 1:
        if(n==1) return nums[0];

        //Edge case 2: if first element is unique
        if(nums[0] != nums[1]) return nums[0];

        //Edge case 3: if last element is unique
        if(nums[n-1] != nums[n-2]) return nums[n-1];

        while(low<=high){
            int mid  = low + (high-low)/2;
            if(nums[mid] != nums[mid-1] && nums[mid] != nums[mid+1]) return nums[mid];
            else{
                if(mid % 2 == 1 && nums[mid-1] == nums[mid] ||
                        mid % 2 == 0 && nums[mid+1] != nums[mid]){
                    low  = mid + 1;
                }else{
                    high  = mid -1;
                }

            }
        }
        return -1;

    }

    public static void main(String[] args){
        int[] nums = {1, 1, 2, 2, 10, 5, 5, 6, 6};
        int ans  = optimalSingleNonDuplicate(nums);
        System.out.println(ans);


    }
}
