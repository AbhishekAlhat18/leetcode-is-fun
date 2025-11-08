package arrays;

import java.util.Arrays;
import java.util.HashMap;


public class TwoSum {
    //Time Complexity is O(n^2)
    //Space Complexity is O(1)
    private static String BruteTwoSum(int[] arr,int target,int[] output){
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {   // j < n or j <= n - 1
                int sum = arr[i] + arr[j];
                if (sum == target) {
                    output[0] = i;
                    output[1] = j;
                    return "Pair: " +Arrays.toString(output);
                }
            }
        }
            return "No pair exists";

    }

    //Optimal Approach O(n)
    //space complexity O(n) // As we are using hashMap
    private static int[] optimalTwoSum(int[] arr,int target, int[] output ){
        HashMap<Integer, Integer> valueIndex = new HashMap<>();
        int n = arr.length;
        for (int i = 0 ; i<n; i ++){
            int partner = target - arr[i];
            if(valueIndex.containsKey(partner)){
                return new int[]{valueIndex.get(partner), i};

            }
            valueIndex.put(arr[i],i);
        }
        return new int[]{};

    }

    public static void main(String[] args) {
        int[] arr = {8, 2, 11, 88, 55, 7, 15};
        int target = 9;
        int[] output = new int[2];
//        String answer = BruteTwoSum(arr,target,output);
         int[] answer = optimalTwoSum(arr,target,output);

        System.out.println(Arrays.toString(answer));

    }
}







