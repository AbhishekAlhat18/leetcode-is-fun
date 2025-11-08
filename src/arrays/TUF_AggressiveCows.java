package arrays;

import java.util.Arrays;

public class TUF_AggressiveCows {
    //TC = O(n)
    public static boolean canWePlace(int[] stalls, int minDist, int k){
        int countCows = 1;
        int last = stalls[0];
        for(int i = 1; i<stalls.length; i++ ){
            if(stalls[i] - last>= minDist){
                countCows++;
                last = stalls[i];
            }
            if(countCows >= k){
                return true;
            }
        }
        return false;
    }


    //BruteForce Approach
    //Time Complexity  = O(max-min) * O(n)
    //Space Complexity = O(1)
    public static int bruteAggressiveCows(int[] stalls, int k){
        Arrays.sort(stalls);
        int limit = stalls[stalls.length-1]  - stalls[0];
        for(int i=1; i<=limit; i++){   //TC = O(max-min)
            if(!(canWePlace(stalls, i, k))) {  //TC = O(n)
                return i-1;
            }
        }
        return limit;
    }
    //TC: O(log(n))*O(n)
    //Space Complexity = O(1)
    public static int optimalAggressiveCows(int[] stalls, int k){
        Arrays.sort(stalls);
        int ans = -1;
        int low  = 0;
        int high = stalls[stalls.length-1] - stalls[0];
        while(low<=high){   //TC: O(log(n))
            int mid = low + (high-low)/2;
            if(!(canWePlace(stalls,mid,k))){ //TC = O(n)
                high = mid - 1;
            }else{
                low = mid + 1;

            }
        }
        return high;
    }
    //Note: The elements in stalls are coordinates meaning stalls[0] and stalls[1] are kind of 3 meters apart
    //then stalls[1] and stalls[2] are 1 meter apart

    public static void main(String[] args){
        int[] stalls = {4,2,1,3,6};
        int k = 2;
        int ans = optimalAggressiveCows(stalls, k);
        System.out.println("The maximum possible minimum distance is: " + ans);

    }
}
