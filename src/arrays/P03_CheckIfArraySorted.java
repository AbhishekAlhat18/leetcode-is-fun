package arrays;

//Check if array is sorted
//Time Complexity  = O(n)
//Space complexity  = O(1)
public class P03_CheckIfArraySorted {
    static boolean isSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) {
                return false;
            }
        }
        return true;

    }

    public static void main(String[] args) {
        int[] arr = {4, 5, 4, 4, 4, 4};
        System.out.println(isSorted(arr));

    }
}
