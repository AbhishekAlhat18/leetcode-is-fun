package arrays;

public class MaximumProductSubArray {


    public static void main(String[] args) {
        int[] arr = {-1,2,3};

        int currentMax = arr[0];
        int currentMin  = arr[0];
        int ans  = currentMax;


        for (int i = 1; i < arr.length; i++) {
            int current  = arr[i];
            int temp = currentMax;
            currentMax = Math.max(current, Math.max(current * currentMax, current * currentMin));
            currentMin = Math.min(current, Math.min(temp, current * currentMin));

            ans = Math.max(ans, currentMax);
        }

        System.out.println("Using Kadane's Approach: "+ans);

        //Intuitive

        int res  = Integer.MIN_VALUE;
        int prefix = 1;
        int suffix = 1;

        for(int i = 0; i < arr.length; i++){
            if (prefix == 0 || suffix == 0){
                prefix = 1;
                suffix = 1;
            }
            prefix*= arr[i];
            suffix*= arr[(arr.length - i) -1];

            res  = Math.max(res, Math.max(prefix,suffix));
        }
        System.out.println("Using prefix and suffix: " +res);

    }
}
