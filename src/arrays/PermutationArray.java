package arrays;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.TreeSet;

public class PermutationArray {
    private static void  getPermutation(int[] nums, int idx, TreeSet<List<Integer>>permutations){
        int n = nums.length;

        if(idx == n){
          List<Integer> perm = new ArrayList<>();
          for(int e : nums){
              perm.add(e);
          }
          permutations.add(perm);
        }

        for(int i=idx; i<n; i++){
            int temp  = nums[idx];
            nums[idx] = nums[i];
            nums[i]  = temp;

            getPermutation(nums, idx+1, permutations);

            //backtrack
            temp = nums[idx];
            nums[idx] = nums[i];
            nums[i] = temp;
        }

    }


    private static int[] linearSearch(int[] nums, List<int[]> permutations){
        for(int j = 0 ; j<permutations.size(); j++){
            boolean found = true;
            int[] n = permutations.get(j);
            for(int i = 0; i<n.length; i++){
                if(n[i] != nums[i]){
                    found  = false;
                    break;
                }
            }
            if(found && j == permutations.size()-1){
                int[] ans  = permutations.getFirst();
                return ans;
            }
            if(found){
                int[] ans  = permutations.get(j+1);
                return ans;
            }

        }
        return new int[]{};
    }

    private static List<Integer> linearSearch2(List<Integer>nums, List<List<Integer>>newPermutation){
        for(int i = 0; i< newPermutation.size(); i++){
            if(newPermutation.get(i).equals(nums)){
               if(i == newPermutation.size()-1){
                   return newPermutation.getFirst();
               }else{
                   return newPermutation.get(i+1);
               }
            }
        }
        return new ArrayList<>();
    }


    //Optimal approach
    private static void optimalNextPermutation(int[] nums){
        int index  = -1;
        int n = nums.length;
        for(int i = n-2; i>=0; i--){
            if(nums[i]<nums[i+1]){
                index = i;
                break;
            }
        }

        if(index == -1){
//            int mid  = n/2;
            int low = 0;
            int high = n-1;
            int mid  = (low + (high-low))/2;
            while(low<=mid){
                int temp = nums[low];
                nums[low] = nums[high];
                nums[high] = temp;
                low++;
                high--;
            }
            return;
        }
        //Step 2: Find the smallest number which is grater than nums[index] in suffix (descending array)
        for (int i = n - 1; i >= 0; i--) {
            if (nums[i] > nums[index]) {
                int temp = nums[i];
                nums[i] = nums[index];
                nums[index] = temp;
                break;
            }
        }

        //Step 3: reverse suffix;
        int low = index+1;
        int high = n-1;
        int mid  = (low +(high-low))/2;
        while(low<=mid){
            int temp = nums[low];
            nums[low] = nums[high];
            nums[high] = temp;
            low++;
            high--;
        }

    }
    public static void main(String[] args){
        int[] nums = {5,4,3,2,1};
        optimalNextPermutation(nums);
        System.out.println(Arrays.toString(nums));
//        TreeSet<List<Integer>>permutations = new TreeSet<>((a,b)->{
//            for(int i = 0; i<a.size(); i++){
//                if(!a.get(i).equals(b.get(i))){
//                    return a.get(i) - b.get(i);
//                }
//            }
//            return 0;
//        });
//        getPermutation(nums,0, permutations);
//        List<List<Integer>> permutationAsList = new ArrayList<>(permutations);
//        List<Integer> numsAsArrayList = Arrays.asList(1,2,3);
//        List<Integer> ans = linearSearch2(numsAsArrayList,permutationAsList);
//        System.out.println(ans);








    }
}
