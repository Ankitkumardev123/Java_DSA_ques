import java.util.*;
public class arrayAllOpe {
    public static void main(String args[]){
        int[] arr=new int[6];
        for (int i = 1; i <= 5; i++)
        arr[i-1]=i;
        //Traversal
        for (int i : arr)
        System.out.print(i+" ");
        System.out.println();
        //insersation
       
        int insertValue=100;
        int pos=2;
        for (int i = 5; i > pos; i--)
        arr[i]=arr[i-1];
       
        arr[pos]=insertValue;
         for (int i : arr)
        System.out.print(i+" ");
        System.out.println();
        //deletion
        int delvalue=100;
        pos=Arrays.binarySearch(arr, delvalue);
        for (int i = pos; i < arr.length-1; i++)
        arr[i]=arr[i+1];
        for (int i = 0; i < arr.length-1; i++)
       System.out.print(arr[i]+" ");
        System.out.println();
    }
}
