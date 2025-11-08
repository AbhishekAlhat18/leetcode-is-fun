package recursion;

public class P03_BinarySearch {

    static boolean binarySearch(int[] arr, int target){
        int start  = 0;
        int end = arr.length -1;

        while(start<=end) {
            int mid = start + (end - start)/2;

            if (arr[mid] == target) {
                return true;
            } else if ( target > arr[mid]) {
                start = mid + 1;

            } else if (target < arr[mid]) {
                end = mid-1;
            }
        }
        return false;


    }
//Time Complexity  = Total number of recursion calls + work done in each call = log(n)
//Space Complexity  = depth of recursion tree(in call stack each stack frames occupies memory)/height o f call stack * memory occupied in each call
     static boolean binSearch(int [] arr, int target,int start,int end){
        if (start <= end){
             int mid = start + (end-start)/2;
             if (arr[mid] == target){
                 return true;
             } else if (target < arr[mid]) {
                  return binSearch(arr,target,start,mid-1);

             } else if (target > arr[mid]) {
                  return  binSearch(arr,target,mid + 1,end);
             }

        }
        return false;

     }
    public static void main(String[] args) {
        int [] arr = {-1,0,3,5,7,12};
        System.out.println(binSearch(arr,12,0,arr.length -1));

    }
}
