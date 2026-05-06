package recursion_problem;

public class powerOfNum {
    static int powerNum(int num,int pow){
        if(pow==0)
        return 1;
        else
        return num*powerNum(num, pow-1);
    }
    public static void main(String args[]){
        System.out.println(powerNum(3, 3));
    }
}
