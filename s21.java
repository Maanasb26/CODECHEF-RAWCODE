// Longest Substring Without Repeating Characters
import java.util.*;
import java.util.HashMap;
public class s21 {
    public static void main (String args [])
    {
        String s1 = "abcabcbb";
        HashMap <Character, Integer >  map = new HashMap<>();

        int ans =0;
        int i =0;
        int j =0;

        for( j =0; j<s1.length(); j++)
        {
            map.put(s1.charAt(j), map.getOrDefault(s1.charAt(j),0)+1);

            while (map.get(s1.charAt(j))>1)
           
            {
                map.put(s1.charAt(i), map.get(s1.charAt(i)) - 1);
                i++;
            }

            ans = Math.max(ans, j-i+1);
  
        }   

        System.out.println(ans);
    }
}
