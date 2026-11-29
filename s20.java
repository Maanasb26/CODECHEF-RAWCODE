// //Longest Substring With At Most K Distinct Characters
import java.util.*;
public class s20 {
    public static int maxlenght (String s1, int k )
    {
        int maxlenght =0;
        HashMap <Character, Integer> map = new HashMap<> ();

        int i =0; 
        int j =0;
        
        for(j =0; j< s1.length(); j++)
        {
            map.put(s1.charAt(j), map.getOrDefault(s1.charAt(j),0)+1);

            while (map.size()>k)
            {
                map.put(s1.charAt(i),  map.getOrDefault(s1.charAt(i),0)-1);

                if(map.get(s1.charAt(i))==0)
                {
                    map.remove(s1.charAt(i));

                }

                i++;
            }

            maxlenght = Math.max(maxlenght, j-i+1);
        }

        return maxlenght;
    }

    public static void main (String args [])
    {
        String s1 = "aaabbccd";
        int k = 2;

        int maxlenght = maxlenght(s1, k);
        System.out.println(maxlenght);
    }
}
