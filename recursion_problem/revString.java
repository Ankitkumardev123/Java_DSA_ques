package recursion_problem;

public class revString {
    static StringBuilder revstring(StringBuilder str,int st,int end){
        if(st>end)
        return str;
        else
        {
            char f1=str.charAt(st); 
            char f2=str.charAt(end); 
            str.setCharAt(st,f2);
            str.setCharAt(end,f1);
            return revstring(str,st+1,end-1);
        }
    }
    public static void main(String args[]){
        StringBuilder str=new StringBuilder("Ankit");
        System.out.println(str);
       str= revstring(str,0,str.length()-1);
        System.out.println(str);
    }
}
