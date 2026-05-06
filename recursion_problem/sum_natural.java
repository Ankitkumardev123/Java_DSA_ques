package recursion_problem;

public class sum_natural {
    //returning sum
    static int sumnatural(int i,int n,int sum ){
        sum+=i;
        if(i==n)
        return n;
        else
        return i+sumnatural(i+1, n, sum);
        
    }
    //printing sum
    static void sum_natural1(int i,int n,int sum ){
        sum+=i;
       if(i==n)
       {
        
        System.out.println(sum);
        return;
       }
       sum_natural1(i+1,n,sum);
        
    }
    public static void main(String args[]){
        System.out.println(sumnatural(1, 5, 0));
        sum_natural1(1, 2, 0);
    }
}
