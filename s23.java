// Minimum Size Subarray Sum with Index 
// {2, 3, 1, 2, 4, 3}
import java.util.ArrayList;

public class s23 {
    public static int solution (int [] arr , int n , int s)
    {

        int ans =Integer.MAX_VALUE;
        ArrayList <Integer> sol = new ArrayList<>();
        int currentsum =0;
       

        int i =0;
        int j =0;
        int startIndex =-1 ; 
        int endIndex = -1 ;

        for(j =0; j< n; j++)
        {
            currentsum = currentsum  + arr[j];
            while (currentsum >= s)
            {

                int prevAns = ans;
                ans = Math.min(ans, j-i+1);

                if (ans != prevAns) {
                    startIndex = i;
                    endIndex = j;
                }

                

                currentsum = currentsum - arr[i]; 
                i++;
            
            }

        }

       System.out.println("Start Index: " + startIndex + ", End Index: " + endIndex);
       

        return ans;
    }
    public static void main (String args [])
    {
        int arr [] = {2, 3, 1, 2, 4, 3};
        int n = arr.length;
        int k = 7;

        int ans = solution(arr, n, k);
        System.out.println(ans);

    }
}
