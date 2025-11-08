package recursion;

public class P01_NFibonacci {

    static int NFib(int n){
        if(n==0 || n==1){
            return n;
        }
        return NFib(n-1) + NFib(n-2);
    }
    public static void main(String[] args) {
        System.out.println(NFib(6));
    }
}
