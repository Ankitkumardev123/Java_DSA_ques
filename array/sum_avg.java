
import java.util.Arrays;
public class sum_avg {
    public static void main(String args[]){
        int[] arr={1,2,3,4,5};
        int sum=0;
        for(int i:arr)
        sum+=i;
        System.out.print("Sum of array="+sum+"\nAvg="+sum/5);
        System.err.println(Arrays.toString(arr));
        
    }
}
