package arrays;

public class P1539_findKthPositive {



    private static int bruteFindKthPositive(int[] nums, int k){
        int missingCount  = 0;
        int index  = 0;
        int i = 1;
        while(missingCount < k && index < nums.length){
            if(nums[index] == i){
                index++;
            }else{
                missingCount++;
                if(missingCount == k) return i;
            }
            i++;
        }
        return nums[nums.length-1] + (k-missingCount);

    }


    private static int brute2FindKthPositive(int[] nums, int k){
        for(int i = 0; i<nums.length; i++){
            if(nums[i]<=k) k++;
            else break;
        }
        return k;
    }

    private static int optimalFindKthPositive(int[] arr, int k){
        //more  = k - missing
        //Step 1 is to find 2 position where the missing number lies. To find this we will find missing number at every index
        int low = 0;
        int high = arr.length - 1;
        while(low<=high){
            int mid = low +(high-low)/2;
            int missing  = arr[mid] - (mid+1);
            if(missing<k){
                low  = mid + 1;
            }else{
                high = mid -1;
            }
        }
        return arr[high] + (k - (arr[high] - (high + 1)));
    }



    public static void main(String[] args){
        int[] nums = {1,2,3,4};
        int ans = optimalFindKthPositive(nums, 2);
        System.out.println(ans);

    }
}
