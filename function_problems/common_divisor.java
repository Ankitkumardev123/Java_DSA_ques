package function_problems;

public class common_divisor {
    static int commondivisor(int a,int b){
        int common_div=1;
        for (int i = 1; i <= Math.min(a,b); i++) {
            if(a%i==0 &&  b%i==0)
            common_div=i;
        }
        return common_div;
    }
    public static void main(String args[]){
        int a=16;
       int  b=12;
      
        System.out.println(commondivisor(a, b));
    }
}
