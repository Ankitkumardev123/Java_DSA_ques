import java.util.Arrays;
public class sorting_arr {
    public static void main(String args[]){
        int[] arr={88,55,1,3,6,145};
        boolean swap=true;
        while (swap!=false) {
            swap=false;
            for(int i=0;i<5;i++)
            {
                if(arr[i]>arr[i+1]){
                    swap=true;
                    int temp=arr[i];
                    arr[i]=arr[i+1];
                    arr[i+1]=temp;
                }
            }
        }
        System.out.print(Arrays.toString(arr));
    }
}
