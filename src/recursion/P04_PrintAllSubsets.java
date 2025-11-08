package recursion;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class P04_PrintAllSubsets {

    //Time complexity = total calls * work done in each call
    //Time complexity  = 2^n subsets * n * O(1) = O(2^n.n)
    //If Array contains duplicates: Time Complexity  = O(nlogn) + O(2^n * n)
    static void subSets(int[] arr,List<Integer> subSet,int current){

        Arrays.sort(arr);//Only include if array is not sorted for subset II

        int n = arr.length;
        if (current  == n){
            System.out.println(subSet);
            return;
        }

        //Inclusion
         subSet.add(arr[current]);
         subSets(arr,subSet,current +1);

        // Backtrack: Remove the last added element
           subSet.removeLast();

        //This part of code can be added if we want to print unique subsets from array that has duplicates
        //This should be added  works if array is sorted ; if not sort array first
           int idx = current +  1;
           while(idx<n && arr[idx] == arr[idx - 1]) idx++;


        // Exclude the current element
           subSets(arr, subSet, idx);


    }
    public static void main(String[] args) {
        List<Integer>subSet  = new ArrayList<>();

        int[] arr = {1,3,2};
        subSets(arr,subSet,0);


    }
}
