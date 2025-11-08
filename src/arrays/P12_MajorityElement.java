package arrays;

public class P12_MajorityElement {

    //Optimal Approach
    //Boyer's Voting Algorithm
    public static int optimalMajorityElement(int[] nums){
        int n = nums.length;
        int count = 0;
        int majorityElement = nums[0];

        for(int i = 0; i < n; i++){
            if(majorityElement == nums[i]){
                count++;
                if(count>n/2){
                    return majorityElement;
                }
            }else{
                count--;
                if(count == 0){
                    majorityElement = nums[i];
                }}
        }
        return majorityElement;


    }
    public static void main(String[] args){
        int[] nums = {2,2,1,1,1,1,1,3};
        int ans  = optimalMajorityElement(nums);
        System.out.println(ans);

    }
}
