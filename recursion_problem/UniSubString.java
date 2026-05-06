package recursion_problem;
import java.util.*;
public class UniSubString {
   
    static void subSquences(String str,int idx,String newStr,HashSet<String> set){
        if(idx==str.length())
        {
            if(!set.contains(newStr)){
                set.add(newStr);
            System.out.println(newStr.contains(" ")?"":newStr);
            }
            return;
        }
       
        subSquences(str, idx+1, newStr+str.charAt(idx),set);
        subSquences(str, idx+1, newStr,set);
    }
    public static void main(String args[]){
        String str="aaa".toLowerCase();
        HashSet<String> set=new HashSet<>();
        subSquences(str, 0, "",set);
    }
}


