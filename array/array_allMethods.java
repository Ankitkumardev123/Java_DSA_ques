import java.util.Arrays ;
import java.util.Collections;
public class array_allMethods {
    public static  void main(String args[]){
        
    Integer[] arr={280,20,70,1,10,55,2};
    Integer[] arr1={280,20,70,1,10,55,2};

    //1.arr.length -> returns length of array
    System.err.println(arr.length);

    //2.Arrays.sort() -> sort a array in ascending order
    Arrays.sort(arr);
    System.out.println(Arrays.toString(arr));
    // in reverse order
    Arrays.sort(arr,Collections.reverseOrder());
    System.out.println(Arrays.toString(arr));

    //3.Arrays.toString() -> converts the array into string format
    System.out.println(Arrays.toString(arr));

    //4.Arrays.equals(arr1,arr2) -> comapare two arrays
    System.out.println(Arrays.equals(arr,arr1));

    //5.Arrays.fill(arr,value) -> fills array with a value
    int arr2[]=new int[5];
    Arrays.fill(arr2,5 );
        System.out.println(Arrays.toString(arr2));

    //6.Arrays.binarySearch(array,element) -> searches a element and returns index of that element
    //important:Array must be sorted
    Arrays.sort(arr1);
    int index = Arrays.binarySearch(arr1, 10);
    System.out.println(10+"="+index);

    //Arrays.copyOf(array,arrayLength) -> copies array into another array
    Integer arr_cpy[]=Arrays.copyOf(arr1, arr1.length);
    System.out.println(Arrays.toString(arr_cpy));

    //Arrays.copyOfRange(array,st_index,end_index) -> copies a subpart of array into another array
    arr_cpy=Arrays.copyOfRange(arr1, 1, 5);
    System.out.println(Arrays.toString(arr_cpy));
    
    //Arrays.deepToString(array) -> used print n-dimensional array
    int[][] arr_dim={
        {1,2,3},
        {4,5,6},
        {7,8,9}
    };
    System.out.println(Arrays.deepToString(arr_dim));




}
}