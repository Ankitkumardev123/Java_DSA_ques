package bitManiputlation.problems;
import java.util.*;

public class powOf2Check {
    public static void main(String args[]){
        Scanner input=new Scanner (System.in);
        int num=input.nextInt();
        //method1:num&(-num)
        boolean result=(num&(-num))==num?true:false;

        int res=(num&(-num))==num?1:0;
        if(num>0 && res==1)
        System.out.println(true);
        else
        System.out.println(false);
        //method2:num&num-1 
        if((num&(num-1))==0)
        System.out.println(true);
        else
        System.out.println(false);
        input.close();
    }
}
