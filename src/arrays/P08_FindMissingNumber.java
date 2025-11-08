package arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class P08_FindMissingNumber {


    //Brute Force Approach 1
    //Time Complexity O(N^2)
    //Space Complexity O(1)
    private static int bruteFindMissing(int[] nums){
        int n = nums.length;

        for(int i = 0; i <= n ; i++){   //Time Complexity O(N^2)
            boolean found  = false;
            for (int num : nums) {
                if (i == num) {
                    found = true;
                    break;
                }
            }
            if(!found){
                return i;
            }
        }
        return -1;
    }

    //Brute Force Approach 2
    //Time Complexity O(N)
    //Space Complexity O(N)
    private static int brute2FindMissing(int[] nums){
        int n = nums.length;
        int key = 1;
        int missing = -1;
        HashMap<Integer,Integer> uniqueNums = new HashMap<>();  //Space Complexity O(N)
        for(int num: nums){   //Time Complexity  = O(N)
            uniqueNums.put(key,num);
            key++;
        }
        for(int i=1 ; i<=n ; i++){
            if(!uniqueNums.containsValue(i)){  //Time Complexity = O(N) + O(N)
                missing = i;
                break;
            }

        }
        return missing;
    }

    //Brute Force Approach 3
    //Time Complexity  = O(N)
    private static int brute3FindMissing(int[] nums){
        int n = nums.length;
        HashSet<Integer> uniqueNums = new HashSet<>(); //Space Complexity = O(N)

        for(int num: nums){
            uniqueNums.add(num);
        }

        for(int i =0; i <=n; i++ ){
            if(!uniqueNums.contains(i)){
                return i;
            }
        }

        return -1;
    }

    //Brute Force Approach 4
    private static int brute4FindMissing(int[] nums) {
        int n  = nums.length;
        int[] frequency = new int[n+1];
        for (int num : nums) {
            frequency[num]++;
        }

        for(int i = 0; i<=n; i++){   //index represent range;
            if(frequency[i] == 0){
               return i;
            }

        }
        return -1;

    }

    private static int optimalFindMissing(int[] nums){
        int n  = nums.length;
        int expectedSum = (n * (n +1))/2;
        int actualSum = 0;
        for (int num : nums) {
            actualSum += num;
        }
        return expectedSum - actualSum;

    }


    public static void main(String[] args){
        int[] nums  = {1,0,3};
        int ans = optimalFindMissing(nums);
        System.out.println(ans);


    }
}
