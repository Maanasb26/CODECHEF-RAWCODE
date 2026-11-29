// count occurances of anagram 
public class S18 {

    public static boolean same (int [] freq1, int []freq2 )
    {
        for(int i =0; i< freq1.length; i++)
        {
            if(freq1[i]!= freq2[i])
            {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        String s1 = "abc";
        String s2 = "abcacb";
        // output -> 3 

        int n1 = s1.length();
        int n2 = s2.length();

        int freq1 [] = new int [26];
        int freq2 [] = new int [26];

        for(char ch : s1.toCharArray())
        {
            freq1[ch -'a']++;

        }

        int i =0;
        int j =0;

        int count =0;

        while (j<n2)
        {
            freq2[s2.charAt(j)-'a']++;
            
            if(j-i+1 ==n1)
            {
                
                if(same(freq1, freq2))
                {
                    count++;
                }
                freq2[s2.charAt(i) - 'a']--;



                i++;
            }

            j++;
        }


        System.out.println(count);

    }
}
