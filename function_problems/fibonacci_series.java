package function_problems;

public class fibonacci_series {
    static void fibon(int range){
        int num1=0;
        int num2=1;
        int num3=0;
        System.err.print(num1+" "+num2);
        for (int i = 0; i < range-2; i++) {
            num3=num1+num2;
            System.err.print(" "+num3);
           num1=num2;
           num2=num3;

        }
    }
    public static void main(String args[]){
        int n=10;
        fibon(n);
    }
}
