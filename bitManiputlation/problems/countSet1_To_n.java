package bitManiputlation.problems;

public class countSet1_To_n {
    public static void main(String args[]){
        int n=2;
        int count=0;
        for (int i = 1; i <= n; i++) {
            int temp=i;
            while((temp|0)!=0)
        {
            if((temp&1)!=0)
            count++;
            temp=temp>>1;
        
        }
        }
        System.out.println(count);

    }
}
