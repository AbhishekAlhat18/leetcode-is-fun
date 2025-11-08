package arrays;

public class P09_MaximumConsecutiveOnes {

    //Brute Force Approach
    //Time  Complexity  = O(N)
    //Space Complexity  = O(1)

    private static int optimalMaxConsecutiveOne(int[] nums) {
        int maxCount = 0;
        int presentCount = 0;
        for (int num : nums) { //Time Complexity  = O(N)
            if (num == 1) {
                presentCount++;
            } else {
                if (presentCount > maxCount) {
                    maxCount = presentCount;
                }
                presentCount = 0;
            }
        }
        if (presentCount>maxCount){
            maxCount = presentCount;
        }
        return maxCount;
    }

    public static void main(String [] args){
        int[] nums = {0,0,1};
        int ans  = optimalMaxConsecutiveOne(nums);
        System.out.println(ans);
    }
}