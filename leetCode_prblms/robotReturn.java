package leetCode_prblms;
import java.util.*;
public class robotReturn {
    static void move_robot(String path){
        
        char[] instruc=path.toUpperCase().toCharArray();
  
        int originY=0;
        int originX=0;
        for (int i = 0; i < instruc.length; i++) {
           if(instruc[i]=='U')
           originY++;
           if(instruc[i]=='D')
           originY--;
           if(instruc[i]=='L')
           originX--;
           if(instruc[i]=='R')
           originX++;

        }
        System.out.println("(x="+originX+",y="+originY+")");
        if(originX==0 && originY==0)
        System.out.println(true);
        else
        System.out.println(false);

    }
     
    public static void main(String args[]){
        move_robot("udlrudb ");
    }
}
