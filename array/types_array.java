 
public class types_array {
    public static void main(String args[]){
        //one dimensional
        //1.creating arr direct with elemnet assignment
        int[] arr={1,2,3};
        for (int i : arr) {
            System.out.println(i);
        }
        //1.creating arr with specoifying lement length
        int[] arr1= new int[3];
        for(int i=1;i<4;i++)
        arr[i-1]=i;
        for ( int i : arr1) 
        System.err.println(i);
        //Multidemsional
        int[][] arr2={{1,2},{3,4,5},{5,6}};
        for(int[] ele : arr2){
           for(int ele1 : ele){
           System.out.println(ele1);
        }
        }
    }
}
