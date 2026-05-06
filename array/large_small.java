

public class large_small {
    public static void main(String args[]){
        int[] arr={1,2,3,4,5};
        int large=0;
        int small=0;
    
        for(int i:arr){
        if (i%2==0) 
        large++;
        else
        small++;
        }
        System.out.println(large+"\t"+small);
    }
}
