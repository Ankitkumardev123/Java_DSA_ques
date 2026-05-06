package bitManiputlation.problems;
import java.util.*;
public class countSetBits {
    public static void main(String args[]){
        Scanner input=new Scanner(System.in);
        int num=input.nextInt();
        int count1=0;
       
        int temp=num;
      
        while(temp!=0)
        {
            if((temp&1)!=0)
            count1++;
            temp=temp>>1;
        }
        System.out.println(count1);
        input.close();
    }
}
