package string;
public class String_allMethods {
    public static void main(String args[]){
        //Ways of creating a string
        //With a string literals
        String name="Ankit";
        //with new keyword
        String name1=new String("ankit");
        //All methods of String
        //.length() -> returns length of string
        System.out.println(name.length());
        //.charAt(index) -> returns char at that index
        System.out.println(name.charAt(2));
        //.substring(from,to) -> extract a part of string
        System.out.println(name.substring(0, 3));
        //string1.equals(string2) -> compare content of two string
        //Here uppercase,lowercase matters
        //return false or true
        System.out.println(name.equals(name1));
        //String1.equalsignorecase() -> compare content two strings
        //Ignores lowercase and uppercase
        System.out.println(name.equalsIgnoreCase(name1));
        //.replace(oldchar,nechar) -> creates a new string with replaced char
        String n=name.replace('n','k');
        System.out.println((n));
        //String1.concat(String2) -> returns new string as concated two strings
        n=name.concat(name1);
        System.out.println(n);
        //.isEmpty() -> checks if a string is empty or not
        System.out.println(name.isEmpty());


    }
}
