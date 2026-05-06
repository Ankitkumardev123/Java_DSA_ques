package sorting_algo;
// 7 | 8 3 1 2
// 7 8 | 3 1 2
// 3 8 7 | 1 2
// 1 3 8 7 | 2
// 1 2 3 8 7
import java.util.*;
public class insertionSort {
    public static void main(String args[]){
        int[] arr={7,8,3,1,2};
        for (int i = 1; i < arr.length; i++) {
            int key=arr[i];
            int j=i-1;
            while(j>=0 && key<arr[j]){
               
                arr[j+1]=arr[j];
               

                j--;
              
            }
                       arr[j+1]=key;
           
        }
       
          System.out.println(Arrays.toString(arr));
    }
}
