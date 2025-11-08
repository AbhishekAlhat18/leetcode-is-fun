package sorting;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class Sort {



    static void insertSort(int[] arr){

        for (int i = 1; i<arr.length; i++){
            int current  = arr[i];
            int previous = i-1;
            while(current<=arr[previous] && previous>0){
                arr[previous + 1] = arr[previous];
                previous-=1;
            }
            arr[previous+1] = current;
        }
    }
    public static void main(String[] args) {
       int[] arr = {1,3,8,2,1,4};
        insertSort(arr);
        for (int val: arr){
           // System.out.print(val +" ");
        }

        List<Integer> ans = new ArrayList<>();
        ans.add(1);
        ans.add(2);

        //System.out.println(ans);
        List<List<Integer>> allSubset = new ArrayList<>();
        allSubset.add(new ArrayList<>(ans));
        ans.remove(0);
        System.out.println(allSubset);

        Function<String,String> functionImplementation = new Function<String, String>() {
            @Override
            public String apply(String s) {
                return "JOHN";
            }
        };

        Optional<String> name = Optional.of("siri");
        String upperCase =  name.map(functionImplementation).orElseThrow(()->new RuntimeException("Name is empty"));
        System.out.println(upperCase);




    }

}
