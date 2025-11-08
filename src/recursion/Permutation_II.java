package recursion;

import java.util.ArrayList;
import java.util.List;

public class Permutation_II {

    static void getPermutation(StringBuilder stb, int idx, List<String> ans){

        if (idx == stb.length()){
            ans.add(stb.toString());
        }

        for(int i  = idx; i < stb.length(); i++){
            swap(stb,idx,i);
            getPermutation(stb,idx + 1, ans);
            swap(stb,idx,i);  //BackTracking

        }
    }

    static void swap( StringBuilder stb, int idx, int i){
        char temp = stb.charAt(idx);
        stb.setCharAt(idx, stb.charAt(i));
        stb.setCharAt(i,temp);
    }

    public static void main(String[] args) {
        String st = "abc";
        StringBuilder stb = new StringBuilder(st);
        List<String> ans = new ArrayList<>();
        getPermutation(stb,0,ans);
        System.out.println(ans.size());
    }
}
