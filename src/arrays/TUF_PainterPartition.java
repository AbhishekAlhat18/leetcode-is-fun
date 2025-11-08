package arrays;



public class TUF_PainterPartition {
    private static int countPainters(int[] arr, int maxUnits){
        int units = 0;
        int painters = 1;
        for(int i = 0; i<arr.length; i++){
            if(units + arr[i] <= maxUnits){
                units+=arr[i];
            }else{
                painters++;
                units = arr[i];
            }
        }
        return painters;
    }
    private static int optimalApproach(int[] arr, int k){
        int low = -1;
        int high = 0;
        for(int num: arr){
            low = Math.max(low,num);
            high+=num;
        }
        while(low<=high){
            int mid  = low + (high-low)/2;
            if(countPainters(arr,mid)<=k){
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }
        return low;

    }
    public static void main(String[] args){
        int[] nums = {10, 20, 30, 40};
        int ans = optimalApproach(nums,2);
        System.out.println(ans);

    }
}
