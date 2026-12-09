public class s19 {
    public static int solution (String s1)
    {
        int level =0;
        int maxlevel=0;

        for(char ch : s1.toCharArray())
        {
            if(ch == '(')
            {
                level++;
                maxlevel = Math.max(maxlevel, level);
            }
            else if (ch == ')')
            {
                level--;
            }
        }

        return maxlevel;
    }

    public static void main (String args [])
    {
        String s1 = "(1+(2*3)+((8)/4))+1";

        int maxlevel = solution(s1);

        System.out.println(maxlevel);
    }
}
