package arrays;

import java.util.ArrayList;
import java.util.Arrays;

public class P11_SortColors {

private static void merge(int[] nums, int low, int mid, int high) {
    int n = nums.length;
    ArrayList<Integer> temp = new ArrayList<>();
    int left = low;
    int right = mid + 1;
    while (left <= mid && right <= high) {
        if (nums[left] <= nums[right]) {
            temp.add(nums[left]);
            left++;
        } else {
            temp.add(nums[right]);
            right++;
        }
    }
    while (left <= mid) {
        temp.add(nums[left]);
        left++;
    }

    while (right <= high) {
        temp.add(nums[right]);
        right++;
    }

    for (int i = low; i <= high; i++) {
        nums[i] = temp.get(i - low);
    }
}

private static void mergeSort(int[] nums, int low , int high){
    if(low>=high) return;
    int mid = (low+high)/2;
    mergeSort(nums,low,mid);
    mergeSort(nums,mid+1,high);
    merge(nums,low,mid,high);

}

//Better Approach
private static void betterSortColor(int[] nums){
    //step 1: Traverse the array and collect count of 0,1,2
    int count0 = 0;
    int count1 = 0;
    int count2 = 0;
    for (int num : nums) {
        if (num == 0) {
            count0++;
        } else if (num == 1) {
            count1++;

        } else {
            count2++;
        }
    }
    for(int i=0; i<count0;i++){   //Time Complexity= O(n)
        nums[i] = 0;
    }
    for(int i=count0;i<count0+count1; i++){  //Time Complexity= O(2n)
        nums[i] = 1;
    }

    for(int i = count0+count1; i < count0+count1+count2; i++){  //Time Complexity= O(3n)
        nums[i]=2;
    }

}

//optimal approach
    //Time Complexity  = O(n)
    //Space Complexity = O(1)
    public static void optimalSortColor(int[] nums){

    //Algorithm  - Dutch National Flag
     //Everything from 0 to low -1 is 0's
     //Everything from low to mid-1 is 1's
     //Everything from mid to high is unsorted   ->initial state of array
     //Everything from high+1 to n-1 is 2's (n is length of array)

    int n = nums.length;
    int low = 0;
    int mid = 0;
    int high  = n-1;
    while(mid<=high){
        if(nums[mid] == 0){
            //swap nums[low], nums[mid]
            int temp = nums[mid];
            nums[mid] = nums[low];
            nums[low] = temp;
            low++;
            mid++;
        } else if (nums[mid] == 1) {
            mid++;

        }else{
            //swap(nums[high], nums[mid])
            int temp = nums[mid];
            nums[mid] = nums[high];
            nums[high]  = temp;
            high--;
        }
    }


    }


    public static void main(String[] args){
    int[] nums = {2,0,2,1,1,0,2,2,1};
    int n = nums.length;
    //mergeSort(nums,0,n-1);
    //betterSortColor(nums);
        optimalSortColor(nums);
    System.out.println(Arrays.toString(nums));

    }
}
