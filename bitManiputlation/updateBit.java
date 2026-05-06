package bitManiputlation;
//update the 2nd bit(Position=1) of a number n t0 1 (0101)=5
public class updateBit {
    public static void main(String args[]){
        int num=5;
        int pos=1;
        int bit=1;
        int bitMask=~(1<<pos);
        num=bitMask & num;
        bitMask=bit<<pos;
        num=num|bitMask;
        System.out.println(num);
    }
}
