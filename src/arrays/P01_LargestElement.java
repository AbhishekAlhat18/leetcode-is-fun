package arrays;//Find Largest Element in array

import java.util.Arrays;

import static java.util.Arrays.sort;

public class P01_LargestElement {

//Brute Force
// Time Complexity  =
//static int largestElement(int[] arr){
//    Arrays.sort(arr);
//
//    return arr[arr.length - 1];
//}

//Optimal solution
//Time Complexity  = O(n)
//Space Complexity  = O(1)
static  int largestElement(int[] arr){
int largest  = arr[0];
for(int i = 0; i< arr.length; i++){
    if (arr[i] > largest){
        largest = arr[i];
    }
}
return largest;
}
    public static void main(String[] args) {
        int[] nums = {8,12,5,7,9};
        System.out.println(largestElement(nums));
    }
}
