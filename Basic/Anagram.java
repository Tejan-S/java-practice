import java.util.*;
public class Anagram {
    public static void main(String[] args) {
        String s1 = "tejanl";
        String s2 = "jnatef";

        s1 = s1.toLowerCase().replace(" "," ");
        s2 = s2.toLowerCase().replace(" "," ");

        if(s1.length() != s2.length()){
            System.out.println("not a Anagram");
                }else{
            System.out.println("NOT ANAGRAM");

        char []a = s1.toCharArray();  
        char []b = s2.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        if(Arrays.equals(a,b)){
            System.out.println("Anagram");
        }
        }
    }
}

