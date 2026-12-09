import java.util.*;
public class s18 {

    static boolean bracket(String s1)
    {
        if(s1.length()==0)
        {
            return false;
        }
        Deque <Character> stack = new ArrayDeque<>();

        for(char c : s1.toCharArray())
        {
            if (c == '(') {
                stack.push(')');
            } else if (c == '{') {
                stack.push('}');
            } else if (c == '[') {
                stack.push(']');
            } 
            else if (stack.isEmpty()||stack.pop() != c)
            {
                return false;
            }
        }




        return stack.isEmpty();
    }
    public static void main (String args [])
    {
        System.out.println("Enter the Bracker type");
        Scanner sc = new Scanner (System.in);

        String s1 = sc.nextLine();

        if(bracket(s1))
        {
            System.out.println("True");
        }
        else
        {
            System.out.println("False");
        }




    }
}
