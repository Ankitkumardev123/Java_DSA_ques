package string;



// stringBuffer & stringbuilder have same methods
public class Buffer_BuilderMethods {
    public static void main(String args[]){
        StringBuilder name=new StringBuilder("Ankit");
        //or
        StringBuffer name1=new StringBuffer("Ankit");
        System.out.println(name);

        //1.string.length() -> length of string
        System.out.println(name.length());

        //2.string.append(string or char) -> add a string char into end of the string
        System.out.println(name.append("Kumar"));

        //3.string.charAt(index) -> returns the char at that index in the string 
        System.out.println(name.charAt(2));

        //4.string.setCharAt(index,char) -> replaces the char with new char at the given index
        name.setCharAt(4, 'T');

        //5.string.capacity() -> returns the current capacity of characters can be stores in the string(including written chars)
        System.out.println(name.capacity());

        //6.string.replace(stIndex,endIndex,oldchar,newchar) -> Replaces the characters in a substring of this sequence with characters
        // in the specified String.
        // The substring begins at the specified start and extends to the character at index end - 1 or to the end of the sequence
        // if no such character exists.
        System.out.println(name.replace(0, name.length()-1, "Ankit Kumar Dash"));

        //string.reverse() -> reverse a string
        System.out.println(name.reverse());

        //7.string.delete(stIndex,endIndex) -> delete a substring of the string
        //important
        //i.deletes the substring with starting index but not with ending index
        //ii.So always insert endIndex+1 as endIndex parameter
        name.reverse();
        //delete from index 5 to end 
        System.out.println(name.delete(5, name.length()));

        //8.string.insert(index,char or string) -> inserts a string or chac at a specifies index
        //returns error if the index is outofbound
        System.out.println(name.insert(5," Kumar Dash"));
        
        

    }
}
