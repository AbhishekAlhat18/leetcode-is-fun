package recursion;

import java.util.ArrayList;
import java.util.List;
public class Permutations {

    //Time Complexity = O(n! * n)
    //Space Complexity  = O(n! + n)  n is space complexity occupied by the call stack as each recursive call adds a new frame to stack
    static void getPermutations(int[] arr, int idx, List<List<Integer>> ans) {
        int n = arr.length;
        if(idx == n){
            List<Integer> currentPermutations = new ArrayList<>();
            for (int val: arr){
                currentPermutations.add(val);
            }
            ans.add(currentPermutations);
            return;
//            for (int val: arr){
//                System.out.print(val);
//            }
//            System.out.println();
//            return;
        }

        for (int i = idx; i<n; i++ ){
            swap(arr,idx,i);
            getPermutations(arr,idx + 1,ans);
            swap(arr,idx,i);
        }

    }

    static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

    }

    public static void main(String[] args) {
        int[] arr = {1,2,3};
        List<List<Integer>> ans = new ArrayList<>();
        getPermutations(arr,0,ans);
        System.out.println(ans);

    }


    /* Dry Run
    *  for getPermutations(arr, 2)
    *  idx  = 2
    *  i = 2
    *  swap (arr,idx,i)
    *  int temp  = arr[2] = 3;
    *  arr[2] = arr[2] = 3;
    *  arr[2] = 3;    1 2 3
    *  i++ = 3
    *  3<3 false;
    *
    * return for getPermutation(arr,1)
    * idx  = 1
    * i = 1
    * swap(arr,idx,i)
    * int temp = arr[idx] = 2;
    * arr[idx] = arr[i] = 2;
    * arr[i] = temp = 2
    * arr[1,2,3]
    * i++;
    * i = 2
    * swap(arr,idx,i)
    * int temp  = arr[idx] = arr[1] = 2
    * arr[1] = arr[2] == 3
    * arr[2] = temp == 2 {1,3,2}
    *
    *
    *
    *
    *
    *
    *
    *
    * boolean [] freq  = new boolean[nums.length]
    * int i = 0
    * freq[0]  = false
    * if(!freq[0]){ //true
    *   freq[0] = true;
    *   ds.add(nums[i]);
    *
    * if(!freq[0]){
    *   x
    * }
    *
    *
    *
    *
    *
    * */






}
