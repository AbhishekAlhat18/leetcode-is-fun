package arrays;/*
Example 1:
Input:
 arr[1,1,2,2,2,3,3]

Output:
 arr[1,2,3,_,_,_,_]

Explanation:
 Total number of unique elements are 3, i.e[1,2,3] and Therefore return 3 after assigning [1,2,3] in the beginning of the array.
 */

import java.util.HashSet;
import java.util.Set;

//Brute Force
//Time Complexity  = O(nlogn) + O(n)  = O(nlogn)
//Space Complexity = O(n)
public class P04_RemoveDuplicatesInPlace {
//    static int removeDuplicates(int[] arr) {
//        Set<Integer> unique = new HashSet<>();
//        for (int val : arr) {       //O(n)
//            unique.add(val);       //O(nlogn)
//        }
//
//        int j = 0;
//        for (int val : unique) {     //O(n)
//            arr[j++] = val;
//
//        }
//        return j;
//    }


//Optimal Approach
//Time Complexity  = O(n)
//Space Complexity  = O(1)
    static int removeDuplicates(int[] arr) {
        int i = 0;
        for(int j = 1; j<arr.length; j++){     //O(n)
            if(arr[i] != arr[j]){
                arr[i+1] = arr[j];
                i++;
            }

        }
     return i+1;
    }


    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 3, 3, 4, 4, 5, 5};
        System.out.println("Size:" + removeDuplicates(arr));

        for (int val : arr) {
            System.out.println(val);
        }
    }

}
