package arrays;


public class NthRootOfNumber {

    private static int bruteNthRootNumber(int n, int m){

        for(int i = 1; i<=m; i++){
            int prod = 1;
           for(int j = 1; j<=n; j++){
                 prod = prod * i;
                 if(prod>m) break;
            }
            if(prod == m) return i;
            else if (prod>m) {
                return -1;
            }
        }
        return -1;
    }

    private static int findPow(int mid, int n, int m){
        //if ans  == m return 1;
        //if ans>m return 2;
        //if ans<m return 0;
        long ans  = 1;
        for(int i=1; i<=n; i++){
            ans = ans * mid;
            if(ans>m) return 2;
        }
        if(ans == m) return 1;
        else return 0;

    }
    private static int optimalNthRootNumber(int n, int m){
        int low  = 1;
        int high  = m;
        while(low<=high){
            int mid  = low + (high-low)/2;
            int midN = findPow(mid,n,m);
            if(midN == 1) return mid;
            else if (midN == 0) low  = mid + 1;
            else high = mid - 1;
        }
        return -1;

    }


    public static void main(String[] args){
        //int ans  = bruteNthRootNumber(2,100);
        int result  = optimalNthRootNumber(2,1000000000);
        System.out.println(result);

    }
}
