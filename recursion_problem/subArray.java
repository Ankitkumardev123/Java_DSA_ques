package recursion_problem;

public class subArray {
    public static void subsets(int[] array,int st,int end){
        if(st==array.length)
        return;
        if(end==array.length){
       subsets(array, st+1, st+1);
       return;
        }
       
        System.out.print("[");
        for (int j = st; j <=end; j++) {
            System.out.print(" "+array[j]);
        }
        System.out.print(" ]\n");
        subsets(array, st,end+1);
    }

    
    public static void main(String args[]){
        int[] array={1,2,3,4};
        subsets(array,0,0);
    }
}
