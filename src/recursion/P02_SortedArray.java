package recursion;//Time complexity is : O(n)
//Space Complexity is O(n)

public class P02_SortedArray {


    static boolean isSorted(int [] arr, int n){

        if(n==1){
            return true;
        }

        if (arr[n-1] >= arr[n-2] ){
             return isSorted(arr,n-1);
        }else {
            return false;
        }
    }
    public static void main(String[] args) {
        int[] arr = {1,2,8,4,5};
        int n = arr.length;
        System.out.println(isSorted(arr,n));
    }
}
