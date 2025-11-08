package sorting;

import java.util.Scanner;

public class P01_SelectionSort {
//Time complexity  = O(n^2)
//Space complexity  = O (1)
   static void selectionSort(int[] arr){
       for(int i = 0; i <= arr.length - 2; i++){    // Or i < n - 1 iterations
           int minIndex  = i;
           for (int j = i + 1; j <= arr.length - 1; j++){ // or j <= n and Time complexity analysis i = 0(n -4) , runs n -1(3) times ; i = 1(n - 3), runs n - 2(2) times; i = 2(n- 2) runs(1) n - 3 times

               if (arr[j] < arr[minIndex]){    //for descending order we can just change  "<" -> ">"
                   minIndex  = j;

               }
           }

               int temp = arr[i];
               arr[i] = arr[minIndex];
               arr[minIndex] = temp;

       }
   }

    public static void main(String[] args) {
        Scanner arrLength = new Scanner(System.in);
        System.out.print("Enter length of array : ");
        int ln  = arrLength.nextInt();
        int[] arr = new int[ln] ;

        for (int i=0; i < ln; i++) {
            Scanner element = new Scanner(System.in);
            System.out.print("Element " +i+ ":");
            int el = element.nextInt();
            arr[i] = el;
        }
        selectionSort(arr);
        for (int val : arr) {
            System.out.print(val + " ");
        }
    }
}
