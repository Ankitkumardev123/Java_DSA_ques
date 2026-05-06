package sorting_algo;

public class bubble_sort {
    public static void main(String args[]){
        int[] array={5,88,20,54,60,20,1,10};
        for (int i : array) {
            System.out.print(i+" ");
        }
        System.out.println();
        boolean great=true;
        for (int i = 0; i < array.length; i++) {
            if(great){
                great=false;
            for (int j = 0; j < array.length-1; j++) {
                if(array[j]>array[j+1]){
                    great=true;
                    int temp=array[j];
                    array[j]=array[j+1];
                    array[j+1]=temp;
                }
               
            }

        }
        }
        for (int i : array) {
            System.out.print(i+" ");
        }
    }
}
