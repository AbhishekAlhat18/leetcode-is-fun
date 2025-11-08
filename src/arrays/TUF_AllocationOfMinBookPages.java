package arrays;

public class TUF_AllocationOfMinBookPages {
    //Step 1: We need to find out minimum number of pages a student can old and max number of
    //pages a  student can hold. Minimum number of pages a student should hold is max(arr[]) and
    //maximum number of student can hold is sum of arr[].

    //Time Complexity = O(n)
    private static int countStudents(int[] arr, int maxPages){
        int studentCount = 1;
        int pagesHold = 0;
        for(int i=0; i<arr.length; i++){
            if(pagesHold + arr[i] <= maxPages){
                pagesHold+=arr[i];
            }else{
                studentCount++;
                pagesHold=arr[i];
            }
        }
        return studentCount;
    }
    //Time Complexity = O((high-low) * n)
    //Space Complexity = O(1)
    private static int bruteAllocationOfMinPages(int[] arr, int m){
        //m is number of students
        int n = arr.length;
        if(m>n){
            return -1;
        }
        int low = -1;
        int sum = 0;
        for(int num: arr){
            low = Math.max(low,num);
            sum+=num;
        }
        int high = sum;
        for(int i = low; i<=high; i++){  //i is pages  //TC = O(high-low)
            if(countStudents(arr,i) == m){      //TC = O(n)
                return i;
            }
        }
        return low;
    }

    //Optimal approach
    //Time Complexity  = (O(log(high-low))*n)
    //Space Complexity = O(1)
    private static int optimalAllocationOfMinPage(int[]arr, int m ){
        int n = arr.length;

        if(m>n){
            return -1;
        }

        int low = -1;
        int sum = 0;
        for(int num: arr){
            low = Math.max(low,num);
            sum+=num;
        }
        int high = sum;
        while(low<=high){
            int mid = low + (high-low)/2;
             if (countStudents(arr,mid)>m) {
                low = mid + 1;
            }else {
                high = mid - 1;
            }
        }
        return low;
    }

    public static void main(String[] args){
        int[] arr = {12, 34, 67, 90};
        int ans = optimalAllocationOfMinPage(arr,2);   //m is number of students
        System.out.println(ans);

    }

}
