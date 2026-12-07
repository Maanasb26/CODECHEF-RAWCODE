import java.util.Arrays;

public class s17 {
    public static void main (String args [])
    {
        int n = 2341;
        String s1 = String.valueOf(n);
        char [] arr1 = s1.toCharArray();

         Arrays.sort(arr1);

         String smallest = new String(arr1);

         StringBuilder largest = new StringBuilder(smallest).reverse();

         String Largest = largest.toString();

         long  n1 = Long.parseLong(Largest);
         long n2 = Long.parseLong(smallest);

         System.out.println(n1-n2);




    }
}
