package sorting_algo;

public class Selection_sort {
    public static void main(String args[]){
        int [] arr={55,1014,20,4,60,2,4778,3,11,90,1};
        for (int i : arr) {
            System.out.print(i+" ");
        }
        
        for (int i = 0; i < arr.length; i++) {
            int min=i;
            for (int j = i+1; j < arr.length; j++) {
            if(arr[min]>arr[j])
                min=j;
            int temp=arr[min];
            arr[min]=arr[i];
            arr[i]=temp;
        }
        System.out.println();
       
    }
     for (int i : arr) {
            System.out.print(i+" ");
        }
        
}
}
