package bitManiputlation.problems;
import java.util.*;
public class findMissingEle {
    public static void main(String args[]){
        Scanner input=new Scanner(System.in);
        int size=input.nextInt();
        int[] arr=new int[size];
        int XOR=0;
        int XOR1=0;
        for (int i = 0; i < size; i++) 
        arr[i]=input.nextInt();
        Arrays.sort(arr);
        for (int i : arr) {
            XOR=XOR^i;
        }
        for (int i = 1; i <= arr[arr.length-1]; i++) 
        XOR1^=i;
        System.out.println(XOR^XOR1);
        input.close();

    }
}
