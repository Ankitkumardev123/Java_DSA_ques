package recursion_problem;

public class occurString {
    public static int first=-1;
    public static int last=-1;
    static void findOcurance(char chr,int idx,String str){
        if(idx==str.length())
        {
            System.out.println("First occur:"+first+"\nlast Ocuur:"+last);
            return;
        }
        if(str.charAt(idx)==chr)
        {
            if(first==-1)
            first=idx;
            else
            last=idx;
        }
        findOcurance( chr, idx+1, str);
        
    }
    public static void main(String args[]){
        String str="abaacdaefaan";
        findOcurance('a' , 0, str);

    }
}
