package recursion_problem;
import java.util.*;
public class isPallindrome {
    static int revNum(int n,int rev){
        if(n==0)
        return rev;
        else
        return revNum(n/10, rev*10+n%10);
    }
    public static void main(String args[

    ]){
        Scanner input=new Scanner (System.in);
        int num=input.nextInt();
        if(num==revNum(num,0))
        System.out.println(true);
        else
        System.out.println(false);
        input.close();
    }
}
