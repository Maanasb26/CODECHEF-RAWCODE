// first negative in every window element 
// input : -1,2,-3,6,-5,-4,1,2
import java.util.*;
public class s16 {
    public static ArrayList <Integer> negative (int arr[], int n , int k)
    {
        ArrayList <Integer>sol = new ArrayList<>();
        Queue <Integer> q = new LinkedList<>();

        int i =0;
        int j =0;
        while (j<n)
        {
            // Add the negative elements to the queue 
            if(arr[j]<0)
            {
                q.add(arr[j]);
            }
            

            if(j-i + 1 ==k)
            {

                if(q.isEmpty())
                {
                    sol.add(0);
                }
                else
                {
                    sol.add(q.peek());
                }


                if(!q.isEmpty() && q.peek() == arr[i])
                {
                    q.poll();
                }
                i++;
            }

            j++;
        }
        return sol;
    }

    public static void main (String args [])
    {
        int arr [] = {-1,2,-3,6,-5,-4,1,2};
        int n = arr.length;
        int k = 3;

        ArrayList <Integer> ans = negative(arr, n, k);

        System.out.println(ans);
    }
}
