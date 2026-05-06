package bitManiputlation.problems;

public class UniqueNumArr {
    public static void main(String args[]){
        int[] arr={2,3,4,3,2};
        int XOR=0;
        for (int i : arr) 
        XOR^=i;
        System.out.println(XOR);
    }
}
