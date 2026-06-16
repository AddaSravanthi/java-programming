
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String t = sc.nextLine();

        if (s.length() != t.length()) {
            System.out.println("Invalid Inputs");
            return;
        }

        LinkedHashMap<Character, Character> mapST = new LinkedHashMap<>();
LinkedHashMap<Character, Character> mapTS = new LinkedHashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);

            if (mapST.containsKey(ch1))
            {
                if (mapST.get(ch1) != ch2) 
                {
                    System.out.println("not an isomorphic strings");
                    return;
                }
            }
            else
            {
                mapST.put(ch1, ch2);
            }
            if (mapTS.containsKey(ch2)) {
                if (mapTS.get(ch2) != ch1) {
                    System.out.println("not an isomorphic strings");
                    return;
                }
            } else {
                mapTS.put(ch2, ch1);
            }
        }
        for(Map.Entry<Character, Character> x:mapST.entrySet())
        {
            System.out.println(x.getKey()+" "+x.getValue());
        }
        System.out.println("isomorphic strings");
    }
}
/*import java.util.*;
class Main{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        String t=sc.next();
        if(s.length()!=t.length())
        {
            System.out.println("Invalid Inputs");
        }
        else
        {
        HashSet<Character> hs=new HashSet<>();
        HashSet<Character> hs2 =new HashSet<>();
        for(int i=0;i<s.length();i++)
        {
            hs.add(s.charAt(i));
        }
        for(int i=0;i<t.length();i++)
        {
        hs2.add(t.charAt(i));
        }
        if(hs.size()==hs2.size())
        {
            System.out.println("isomorphic strings");
        }
        else
        {
            System.out.println("not an isomorphic strings");
        }
        }
        
    }
}*/
