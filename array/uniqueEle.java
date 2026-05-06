import java.util.*;
class uniqueEle{
    public static void main(String args[]){
        int[] arr={1,1,3,3,3,100,5,5,7,7,6,6};
        int unique=arr[0];
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
       for (int i = 1; i < arr.length-1; i+=2){
       if(unique==arr[i] )
       unique=arr[i+1];
    }

      
 System.out.println(unique);
      
       }
      
      
    }
