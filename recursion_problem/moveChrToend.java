package recursion_problem;

public class moveChrToend {
    static String moveChr(String str,char movechr,String newStr,int idx,int count){
        if(idx==str.length()){
            for (int i = 0; i < count; i++)
            newStr+=movechr;
            return newStr;
        }
        else{
            if(str.charAt(idx)!=movechr)
            newStr+=str.charAt(idx);
            else
            count++;
            return moveChr(str, movechr, newStr, idx+1, count);
        }
        
    }
    public static void main(String args[]){
        String str="axbcxxd";
        System.out.println(str);
        str= moveChr(str, 'x', "", 0, 0);
        System.out.println(str);
    }
}
