package bitManiputlation;
//flip the value of 2nd bit(position=1) of number n(1010)=10
public class toggleBit {
    public static void main(String args[]){
        int num=10;
        int pos=1;
        int bitMask=1<<pos;
        System.out.println(num^bitMask);
    }
}
