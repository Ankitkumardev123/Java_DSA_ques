package bitManiputlation.problems;
import java.util.*;

public class IthBitIsSame {
    public static void main(String args[]){
        Scanner input=new Scanner(System.in);
        int num1=input.nextInt();
        int num2=input.nextInt();
        int pos=input.nextInt();
        int BitMask=1<<pos;
        if(((num1&BitMask)==(num2&BitMask)) )
        System.out.println("Same");
        else
        System.out.println("Not,same");
        input.close();
    }
}
