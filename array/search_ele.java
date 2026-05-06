import java.util.*;
public class search_ele {
    public static void main(String args[]){
        int[] arr=new int[5];
        Scanner input=new Scanner(System.in);
        for (int i = 0; i < 5; i++){
            arr[i]=input.nextInt();
            }
        System.out.println(Arrays.toString(arr));
        int ele=input.nextInt();
        for (int i = 0; i < arr.length; i++)
        if(arr[i]==ele)
        System.out.println(ele+"'s index="+i);
        input.close();
    }
}
