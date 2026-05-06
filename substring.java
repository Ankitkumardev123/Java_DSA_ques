public class substring {
    static void subarray(int[] arr,int st,int end){
        if(st==arr.length)
        return;
        if(end==arr.length){
        subarray(arr, st+1, st+1);
        return;
        }
         System.out.print("[");
       for (int i = st; i <=end ; i++) 
        System.out.print(arr[i]+" ");
    System.out.print("]\n");
    subarray(arr, st, end+1);
    }
    public static void main(String[] args) {
       int[] arr={1,2,3};
       subarray(arr,0,0); 

    }
}
