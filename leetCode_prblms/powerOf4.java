package leetCode_prblms;

public class powerOf4 {
     static boolean power4(int n) {
       
    boolean bool=true;
        if(n>=4)
        while(n!=1 || bool==true)
        {
      
        if(n/4!=){
            System.out.println(n);
        return false;
        }
          n/=4;
        }
        return bool;
    }
    
    public static void main(String args[]){
        System.out.println(power4(16));
    }
}
