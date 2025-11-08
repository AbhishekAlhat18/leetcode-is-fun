package arrays;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicates {

    //Time Complexity O(n) + o(n)
    //Space Complexity O(n)
    private static int bruteRemoveDuplicate(int[] nums){
        Set<Integer> uniqueNums = new LinkedHashSet<>(); //Preserves Order  // Space Complexity )(n)
        for (int num : nums) { //Time Complexity O(n)
            uniqueNums.add(num);
        }
        int k= 0;
        for (int element: uniqueNums){ //Time Complexity O(n)
            nums[k] = element;
            k++;
        }
        return  k;
    }

    //Time Complexity  = O(n)
    //Space Complexity = O(1)
    private static int optimalRemoveDuplicates(int[] nums){
        int n = nums.length;
        int i = 0;
        for (int j = 1; j < n; j++){ //O(n)
            if (nums[j] != nums[i]){
                i++;
                nums[i] = nums[j];
            }
        }
        return i+1;
    }

    public static void main(String[] args) {
        int [] nums = {0,0,1,1,1,2,2,3,3,4};
        //int ans = bruteRemoveDuplicate(nums);
        int ans = optimalRemoveDuplicates(nums);

        System.out.println(ans);
        System.out.println(Arrays.toString(nums));
    }
}
