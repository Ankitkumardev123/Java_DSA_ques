package leetCode_prblms;
import java.util.Arrays;
public class TwoSum {
    public static void main(String args[]){
        int[] arr={3,6,4,7};
        int num=9;
        int[] arr1=new int[2];
        for (int i = 0; i < arr.length-1; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if(arr[i]+arr[j]==num)
            {
                arr1[0]=i;
                arr1[1]=j;
               
                

                .
                 break;
            }
            }

            
        }
        System.out.println(Arrays.toString(arr1));
    }
}
