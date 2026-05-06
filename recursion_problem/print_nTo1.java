package recursion_problem;

public class print_nTo1 {
    //1 to n
    static void print1(int n){
       
        if(n==0){
        return ;
        }
         System.out.println(n);
       print1(n-1);
       

        
    }
    //n to 1
    static void print(int n){
       
        if(n==0)
        return ;
         System.out.println(n);
       print(n-1);
        
    }
    public static void main(String args[]){
    
        print1(5);
    }
}
