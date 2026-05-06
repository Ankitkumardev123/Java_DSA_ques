package string;

public class compareClasses {
    public static void main(String args[]){
        //Here string builder faster than normal string class
        String name="";
        for (int i = 0; i < 10000; i++) {
            name+="h";
         name+="e";
         name+="l";
         name+="l";
         name+="0";
        }
         
         
         System.out.println(name);
         StringBuilder name1=new StringBuilder("");
         name1.append("h");

       
        for (int i = 0; i < 10000; i++) {
             name1.append("e");
         name1.append("l");
         name1.append("l");
         name1.append("o");
        }
        System.out.println(name1);
       
         
    }
}
