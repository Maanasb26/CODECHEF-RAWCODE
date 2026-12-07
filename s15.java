import java.util.*;
public class s15 {
    public static String Stringompression (String s1)
    {
        StringBuilder ans = new StringBuilder();

        HashMap <Character, Integer> map = new HashMap<>();

        for(char ch : s1.toCharArray())
        {
            if(map.containsKey(ch))
            {
                map.put(ch, map.getOrDefault(ch, 0)+1);
            }
            else
            {
                map.put(ch,1);
            }
        }

        for(char key : map.keySet())
        {
            ans.append(key);
            if(map.get(key)>1)
            {
                ans.append(map.get(key));
            }
            
        }

        return ans.toString();

        
    }

    public static void main (String args [])
    {
        String result = Stringompression("abbccc");
        System.out.println(result);

        
    }


}
