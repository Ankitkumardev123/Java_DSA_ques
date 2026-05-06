package bitManiputlation.problems;

public class TwoUnique {
    public static void main(String args[]){
        int[] arr={1,2,3,2,3,4};
        int XOR=0;
        for (int i : arr)
        XOR=XOR^i;
        int setBit=XOR&-XOR;
        int unique1=0;
        int unique2=0;
        for (int i : arr) 
            if((i&setBit)!=0)
            unique1^=i;
            else
            unique2^=i;
        System.out.println(unique1+" "+unique2);
    }
}
