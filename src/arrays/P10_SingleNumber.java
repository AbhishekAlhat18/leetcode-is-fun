package arrays;

import java.util.HashMap;
import java.util.Map;

public class P10_SingleNumber {

    private static int bruteSingleNumber(int[] nums){
        HashMap<Integer,Integer> numFreq = new HashMap<>();  //space complexity  = O(n)

        for(int num:nums){  //Time complexity  = O(n)
            if(numFreq.containsKey(num)){
                int freq = numFreq.get(num);
                freq++;
                numFreq.put(num,freq);
            }else {
                numFreq.put(num, 1);
            }
        }
        for (Map.Entry<Integer,Integer> entry: numFreq.entrySet()){ //Time Complexity  = O(n) + O(n) = O(n)
            if(entry.getValue() == 1){
                return entry.getKey();
            }
        }
        return -1;

    }

    private static int brute2SingleNumber(int[] nums){
        int n = nums.length;
        int count = 0;
        for (int num : nums) {
            for (int i : nums) {
                if (num == i)
                    count++;
            }
            if (count == 1) {
                return num;
            }
        }
        return -1;

    }
    public static void main(String[] args){
        int[] nums = {4,1,2,1,2};
        int ans = brute2SingleNumber(nums);
        System.out.println(ans);

    }
}
