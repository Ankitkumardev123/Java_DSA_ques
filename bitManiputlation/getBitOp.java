package bitManiputlation;
import java.util.*;
public class getBitOp {
    public static void main(String args[]){
        Scanner input=new Scanner(System.in);
        int num=input.nextInt();
        int pos=input.nextInt();
        int bitmask=1<<pos;
        System.out.println((num&bitmask));
        if((num&bitmask)==0)
        System.out.println(0);
        else
        System.out.println(1);
        input.close();
    }
}
