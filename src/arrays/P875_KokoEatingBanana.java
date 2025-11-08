package arrays;


public class P875_KokoEatingBanana {


    //Time Complexity  =  O(n) + O(n X max) = O(n x Max)
    //Space Complexity = O(1)
    private static int bruteKokoEatingBanana(int[] nums, int h){
        int n = nums.length;

        int max = Integer.MIN_VALUE;


        //step 1: Find Maximum elements in nums
        //Time Complexity = O(n)
        for(int num: nums){
            max = Math.max(max, num);
        }

        //step 2:Iterate over each pile and calculate hours taken to eat all bananas
        //start with k as 1 banana/hr
        //Time Complexity  = O(n  x max)
        for(int k = 1; k<=max; k++){
            int totalHours = 0;
            for (int num : nums) {
                totalHours += (num + k-1)/k;  //Or Directly can use API Math.ceilDiv(int x, int y)
            }
            if(totalHours<=h){
                return  k;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        int[] nums = {1000000000, 1000000000};
        int ans  = bruteKokoEatingBanana(nums, 3);
        System.out.println(ans);

    }
}
