public class bitmani{
    public static void main(String[] args) {
        int num=5;//0101
        int bitmask=1;
        //set bit 1 at pos 1(5 to 7)
        int pos=1;//0001
        bitmask=1<<1;//0010
        num|=bitmask;//0111
        System.out.println(num);
        //clear bit =clear the set bit at pos 2(7 to 3)
        pos=2;//0100
        bitmask=~(1<<2);//1011
        num&=bitmask;//0011
        System.out.println(num);
        // update bit=upadte the bit at pos 3 with set bit(1)(7 to 11)
        pos=3;//1000
        bitmask=~(1<<3);//0111
        num&=bitmask;//0011
        bitmask=1<<3;//1000
        num|=bitmask;//1011
        System.out.println(num);




    }
}