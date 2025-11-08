package sorting;

import java.util.Scanner;

public class P03_InsertionSort {
    //Time complexity  = Best Case O(n) //inner while loop will not execute
                        //Worst Case = O(n^2)
    static void insertionSort(int[] arr){


//        int n = arr.length;
//        for(int i = 1; i < n; i++){
//            int current  = arr[i];
//            int previous  = i-1;
//            while(previous>=0 && arr[previous] < current){   //descending order
//                arr[previous + 1] = arr[previous];
//                previous = previous - 1;
//            }
//            arr[previous + 1] = current;
//        }
//


    /**/
        int n = arr.length;
        for(int i = 0; i<=n-1; i++){
            int j = i;
            while(j > 0 && arr[j-1] < arr[j]){
                int temp = arr[j];
                arr[j] = arr[j-1];
                arr[j-1] = temp;
                j--;
            }
        }
    }

    static void fibbo(int n){
            //0 1 1 2 3 5
            int first  = 0;
            int second  = 1;
            int next;

            if (n<=0){
                System.out.println("No valid input");
            }
            if (n>=1){
                System.out.println(first);
            }

            if (n>=2){
                System.out.println(second);

                for(int i =3; i <= n; i++){
                    next  = first + second;
                    System.out.println(next);
                    first = second;
                    second = next;



                }
            }


    }


  




    public static void main(String[] args){
//        int[] arr = {16,1,5,12,3};
////        insertionSort(arr);
//        for(int val: arr){
//            System.out.print(val +" ");
//        }
//
//        System.out.print("Enter value for n: ");
//        Scanner input = new Scanner(System.in);
//        int n = input.nextInt();
//        fibbo(n);

        //printNums(4);
    }
}
