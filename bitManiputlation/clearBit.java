package bitManiputlation;
//clear the 3rd bit (position=2) pf a numer n(0110)=6
public class clearBit {
    public static void main(String args[]){
        int n=6;
        int pos=2;
        int bitMask=~(1<<pos);
        System.out.println(bitMask&n);
    }
}
