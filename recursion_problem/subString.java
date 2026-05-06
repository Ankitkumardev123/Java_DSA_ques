package recursion_problem;

public class subString {
    static void subSquences(String str,int idx,String newStr){
        if(idx==str.length())
        {
            System.out.println(newStr.contains(" ")?"":newStr);
            return;
        }
         subSquences(str, idx+1, newStr+str.charAt(idx));
     subSquences(str, idx+1, newStr);
    
       
    }
    public static void main(String args[]){
        String str="abc".toLowerCase();
        subSquences(str, 0, "");
    }
}
