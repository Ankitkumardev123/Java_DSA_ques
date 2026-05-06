
import java.util.Arrays;
public class array_copy {
    public static void main(String args[]){
        int[] arr={55,88,2,4,5,66};
        int[] cpy=new int[arr.length];
        for(int i=0;i<5;i++)
        cpy[i]=arr[i];
        System.err.println(Arrays.toString(cpy));

        
    }
}
