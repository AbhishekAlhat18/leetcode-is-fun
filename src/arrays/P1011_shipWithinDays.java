package arrays;



public class P1011_shipWithinDays {
    private static boolean shipCapacity(int[] weights, int days, int capacity){
        int currentLoad = 0;
        int day = 1;
        //Time Complexity = O(n)
        for(int w: weights){
            if(currentLoad + w <= capacity){
                currentLoad+=w;
            }else{
                currentLoad = w;
                day++;
                if(day>days){
                    return false; //early exit

                }
            }
        }

        return day <= days;

     }

     //Total Time Complexity =  O(n) + O((totalWeight -  maxWeight + 1) * n) =  O((totalWeight -  maxWeight + 1) * n)
    private static int bruteShipWithinDays(int[] weights, int days){
        int maxWeight = Integer.MIN_VALUE;
        int totalWeight = 0;

        //Time Complexity = O(n)
        for(int w: weights){
            maxWeight = Math.max(maxWeight, w);
            totalWeight+=w;

        }
        //Time Complexity O(totalWeight -  maxWeight + 1);
        for(int capacity = maxWeight; capacity<=totalWeight; capacity++){
            //Time Complexity = O((totalWeight -  maxWeight + 1) * n)
            if(shipCapacity(weights, days, capacity)){
                return capacity;
            }
        }
        return totalWeight;


    }
    public static void main(String[] args){
        int[] weights = {3,2,2,4,1,4};
        int capacity = bruteShipWithinDays(weights,3);
        System.out.println(capacity);

    }
}
