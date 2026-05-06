package recursion_problem;

public class fibonacci_series {
    static void fibonacci(int range,int num1,int num2){
        int sum=num1+num2;
        System.out.print(" "+sum);
        if(range==1)
        return;
       
        fibonacci(range-1, num2,sum );

    }
    public static void main(String args[]){
        int range=7;
        System.out.print("0 1");
        fibonacci(range-2, 0, 1);
    }
}
