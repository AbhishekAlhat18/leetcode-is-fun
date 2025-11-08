package arrays;

public class P1482_MakeMBouquets {


    private static int bruteMinDay(int[] bloomDay,int m, int k ){

        int n = bloomDay.length;

        if((long) m * k > n){
            return -1;
        }
        int minDay = Integer.MAX_VALUE;
        int maxDay = Integer.MIN_VALUE;

        //Step 1: Find min and max day that is range where atleast one flower will bloom for min day and all flowers till max day
        for(int day: bloomDay){
            minDay = Math.min(minDay, day);

        }

        for(int day: bloomDay){
            maxDay = Math.max(maxDay, day);
        }


        for(int day=minDay; day<=maxDay; day++){
           int flowers = 0;
            int bouquet = 0;
           for(int d: bloomDay){
               if(d<=day){
                   flowers+=1;
                   if(flowers==k){
                       bouquet+=1;
                       flowers = 0;
                       if(bouquet == m){
                           return day;  //early exit
                       }
                   }
               }else{
                  flowers = 0; //reset adjacency
               }
           }

        }
        return -1;
    }

    private static boolean possible(int[] bloomDay, int day ,int m , int k){

        int totalBoutique = 0;
        int consecutive = 0;
        for(int d: bloomDay){
            if(d<=day){
              consecutive++;
            }else{
                totalBoutique = totalBoutique + consecutive/k;
                consecutive = 0;
            }
        }
        totalBoutique = totalBoutique + consecutive/k;
        return totalBoutique >= m;

    }

    private static int betterMinDay(int[] bloomDay, int m, int k){

        int minDay = Integer.MAX_VALUE;
        int maxDay = Integer.MIN_VALUE;
        for(int d: bloomDay){
            minDay = Math.min(minDay,d);
        }
        for(int d: bloomDay){
            maxDay = Math.max(maxDay,d);
        }

        for(int d = minDay; d<=maxDay; d++){
            if (possible(bloomDay,d,m,k)){
                return d;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        int[] bloomDay = {1,10,3,10,2};
        int ans  = betterMinDay(bloomDay,3,1);
        System.out.println(ans);

    }
}
