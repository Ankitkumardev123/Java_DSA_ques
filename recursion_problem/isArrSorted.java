package recursion_problem;

public class isArrSorted {
    public static boolean sorted=true;
    static void isSorted( int idx,int[]arr){
        if(sorted!=true || idx==arr.length-1)
        {
            System.out.println(sorted);
            return;
        }
        if(arr[idx]>arr[idx+1] && arr[idx]!=arr[idx+1])
        sorted=false;
        isSorted(idx+1, arr);

    }
    public static void main(String args[]){
        int[] arr={1,100,2,3,4,5};
        isSorted(0, arr);
    }
}
