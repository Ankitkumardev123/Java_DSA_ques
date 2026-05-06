package recursion_problem;

public class removeDupChr {
    public static boolean[] map= new boolean[26];
    static String removeDupChr(String str,int idx,String newStr){
        if(idx==str.length()){
            return newStr;
        }
        else{
        if(map[str.charAt(idx)-'a']!=true)
        {
            map[str.charAt(idx)-'a']=true;
            newStr+=str.charAt(idx);
        }
        return removeDupChr(str, idx+1, newStr);
    }
    }
    public static void main(String args[]){
        String str="abccdbaxdwe";
        str=removeDupChr(str, 0, "");
        System.out.println(str);
        

    }
}
