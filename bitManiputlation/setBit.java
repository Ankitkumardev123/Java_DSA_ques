package bitManiputlation;

//set the 1st bit (position=0) of number(0110)=6
public class setBit {
    public static void main(String args[]){
        int num=6;
        int pos=0;
        int bitmask=1<<pos;
        System.out.println(num|bitmask);

    }
}
