package string;
import java.util.*;
public class reverseString {
    public static void main(String args[]){
        StringBuilder name=new StringBuilder("Ankit");
        int st=0;
        int end=name.length()-1;
   
       
        while(st<end){
            char firstChar=name.charAt(st);
            char lastChar=name.charAt(end);
            name.setCharAt(st, lastChar);
            name.setCharAt(end, firstChar);
           st++;
           end--;

        }
      
        System.out.println(name);

    }
}
