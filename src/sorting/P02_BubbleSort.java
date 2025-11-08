package sorting;

public class P02_BubbleSort {
//Time complexity = O(n^2) Worst Case
//                  =  O(n) Best case in case of sorted array

    static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = n - 1; i>0; i-- ){   //OR  //for (int i =0; i < n- 1; i++)
           boolean didSwap = false;
            for (int j = 0; j <= n - 2; j++) {
                if (arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    didSwap = true;
                }

            }
            if (!didSwap){                //If true this means the array is already sorted
                break;
            }
        }

    }

    public static void main(String[] args) {
        int[] arr = {5,4,3,2,1};
        bubbleSort(arr);


        for (int val : arr) {
            System.out.print(val + " ");
        }


    }
}
