
import java.util.Scanner;
public class array_create {
    //datatype[] arr_name= new datatype[size]
    public static void main(String[] args){
    System.out.print("Enter size:");
    Scanner input=new Scanner(System.in);
    int size=input.nextInt();
    int[] arr=new int[size];
    for(int i=0;i<size;i++)
        arr[i]=input.nextInt();
    for(int i:arr)
    System.out.println(i);
    input.close();
    }
    
}
