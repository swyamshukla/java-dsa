import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/// using take and skip recursion 


public class powerSet {
    static List<String> li = new ArrayList<>();
    static void subsequence(String str,String result,int i){

        if(i==str.length()){
            li.add(result);
            return ;
        }

        char ch = str.charAt(i);
        subsequence(str, result+ch, i+1); // include kro
         subsequence(str, result, i+1); // exclude kro
    }

    public static void main(String[] args) {


        String str = "abc";
    subsequence(str, "", 0);
   
        Collections.sort(li);
         li.remove(0);
        System.out.println(li);
    }
}