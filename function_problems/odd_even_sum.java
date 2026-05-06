package function_problems;

public class odd_even_sum {
    static int sum_odd(int n){
        int sum=0;
        for (int i = 1; i <= n; i++) 
        if(i%2!=0){
        System.out.print(i+"+");
        sum+=i;
        }
        return sum;
        
    }
    public static void main(String args[]){
        int n=5;
        System.err.println("="+sum_odd(n));
    }
}
