package bitManiputlation.problems;
import java.util.*;
public class removeLastBitSet {
    public static void main(String args[]){
        Scanner input=new Scanner(System.in);
        int num=input.nextInt();
        //method one
        int bitMask=1;
        for (int i = 0; i>=0; i++) {
            bitMask=1<<i;
            if((bitMask&num)!=0 || num==0)
            break;
        }
        bitMask=~bitMask;
  
        System.out.println(bitMask&num);
        //method two
        System.out.println((num&(num-1)));
    }
}
