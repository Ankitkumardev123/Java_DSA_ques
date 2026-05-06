import java.util.*;
public class hello {
    public static void main(String args[]){
        System.out.println("Hello,Welcome to java!");
        Scanner input=new Scanner(System.in);
        String str=input.nextLine();
        String[] str1=str.split(" ");
       System.out.println(Arrays.toString(str1));
       input.close();
    }
}
