package arrays;

//Find Second Largest and Second Smallest Element
//Optimal Approach
//Time Complexity = O(N)
//Space Complexity = O(1)
public class P02_SecondLargestElement {

    static int secondLargestElement(int[] arr) {
        int largest = arr[0];
        int secondLargest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];


            }else if (arr[i] > secondLargest && arr[i] != largest){
                secondLargest = arr[i];
            }

        }
        return secondLargest;

    }

    static int secondSmallestElement(int[] arr){
        int smallest = arr[0];
        int secondSmallest = Integer.MAX_VALUE;

        for(int i = 0; i<arr.length; i++){
            if (arr[i] < smallest){
                secondSmallest  = smallest;
                smallest = arr[i];

            } else if (arr[i] < secondSmallest && arr[i] != smallest) {
                secondSmallest = arr[i];
            }
        }
        return secondSmallest;
    }

    public static void main(String[] args) {
    int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println(secondLargestElement(arr));
        System.out.println(secondSmallestElement(arr));
    }
}
