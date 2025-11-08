package arrays;

import java.util.ArrayList;
import java.util.Arrays;

public class P16_RearrangeArray {
    private static void bruteRearrangeArray(int[] nums){
        int n  = nums.length;
        boolean[] visitedIndex = new boolean[n];
        int[] result  = new int[n];
        int temp = 0;
        boolean needPositive  = true;  //initially  we require positive number


        while(temp<n){
            for(int i=0; i<n; i++){
                if(visitedIndex[i]) continue;

                if(needPositive &&  nums[i]>0){
                        result[temp] = nums[i];
                        visitedIndex[i] = true;
                        needPositive = false;
                        temp++;
                        break;

                }

                if(!needPositive && nums[i]<0){
                        result[temp] = nums[i];
                        visitedIndex[i] = true;
                        needPositive = true;
                        temp++;
                        break;
                }
            }
        }

        for(int i=0; i<n; i++){
            nums[i] = result[i];
        }

    }


    //brute force
    //Time Complexity = O(n)
    //Space Complexity = O(n)
    private static void brute2RearrangeArray(int[] nums){
        int n = nums.length;
        int[] positive  = new int[n/2];  //Space complexity = O(n)
        int[] negative = new int[n/2];   //Space Complexity = O(n)
        int j = 0;
        int k = 0;
        for (int num : nums) {    //Time Complexity  =  O(n)
            if (num > 0) {
                positive[j] = num;
                j++;
            } else {
                negative[k] = num;
                k++;
            }
        }
        j = 0;
        k = 0;

        for(int i = 0; i<n; i++){ //Time Complexity = O(n) + O(n)
            if(i%2 == 0){         //index based insertion;
                nums[i] = positive[j];
                j++;
            }else{
                nums[i] = negative[k];
                k++;
            }
        }
    }

    //optimal approach
    private static void optimalRearrangeArray(int[] nums){
        int[] res = new int[nums.length];
        int posIndex = 0;
        int negIndex = 1;

        for(int num: nums){
            if(num>0 ){
                res[posIndex] = num;
                posIndex = posIndex+2;
            }else{
                res[negIndex] = num;
                negIndex = negIndex+2;
            }
        }

        for(int i = 0; i<nums.length; i++){
            nums[i] = res[i];
        }
    }

    //Variant 2 : If pos&neg are not equal;
    private static void variantRearrangeArray(int[] nums){
        ArrayList<Integer> pos = new ArrayList<>();
        ArrayList<Integer> neg = new ArrayList<>();
        int n = nums.length;
        for(int num: nums){
            if(num>0){
                pos.add(num);
            }else{
                neg.add(num);
            }
        }
        //if pos are greater than neg
        int i = 0;
        int j = 0;
        int currentIndex = 0;


        if(pos.size()> neg.size()){
            for(int k=0; k< neg.size()*2; k++){
                if(k%2==0){
                    nums[k] = pos.get(i);
                    i++;
                }else{
                    nums[k] = neg.get(j);
                    j++;
                }
                currentIndex = k;

            }

            for(int k = currentIndex+1; k<n; k++){
                nums[k] = pos.get(i);
                i++;
            }

        }else{
            for(int k=0; k< pos.size()*2; k++){
                if(k%2==0){
                    nums[k] = pos.get(i);
                    i++;
                }else{
                    nums[k] = neg.get(j);
                    j++;
                }
                currentIndex = k;

            }
            for(int k=currentIndex+1; k<n; k++){
                nums[k] = neg.get(j);
                j++;
            }
        }
    }

    //Variant 2:  better code
    private static void variantBetterCodeRearrangeArray(int[] nums){
        ArrayList<Integer> pos = new ArrayList<>();
        ArrayList<Integer> neg = new ArrayList<>();

        for(int num:nums){
            if(num>0) pos.add(num);
            else neg.add(num);
        }

        int i = 0, j = 0, k =0;
        while(i< pos.size() && j< neg.size()){
            nums[k++] = pos.get(i++);
            nums[k++] = neg.get(j++);
        }

        while(i< pos.size()){
            nums[k++] = pos.get(i++);
        }

        while(j< neg.size()){
            nums[k++] = neg.get(j++);
        }
    }



    public static void main(String[] args){
        int[] nums ={-1,1,-1,3,-2};   //1,-3, 2, -4, 7, -5, 8, 6, 11
        variantRearrangeArray(nums);
        System.out.println(Arrays.toString(nums));

    }
}
