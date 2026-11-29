// n = lenght of the array;
// s = target sum; 
import java.util.*;
public class s15 {
    public static ArrayList <Integer> sumindex (int arr [], int n, int s )
    {
        ArrayList <Integer> sol = new ArrayList<>();

        int currentsum =0;

        int i =0; 
        int j =0;

        while (j<n)
        {
            currentsum = currentsum + arr[j];

            while (currentsum >s && i < j)
            {
                currentsum = currentsum - arr[i];
                i++;
            }


            if(currentsum == s)
            {
                sol.add(i+1);
                sol.add(j+1);

                return sol;
            }
            j++;
        }

        sol.add(-1);
        return  sol;
        
    } 

    public static void main (String args [])
    {
        int arr [] =  {1,2,3,5,7};

        int n = arr.length;
        int s = 15;

        ArrayList <Integer> ans = sumindex(arr,n,s);

        System.out.println(ans);

    }
}
