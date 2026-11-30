// Minimum Size Subarray Sum

import java.util.ArrayList;

public class s22 {
    public static int solution (int [] arr , int n , int s)
    {

        int ans =Integer.MAX_VALUE;
        int currentsum =0;
       

        int i =0;
        int j =0;

        for(j =0; j< n; j++)
        {
            currentsum = currentsum  + arr[j];
            while (currentsum >= s)
            {

                ans = Math.min(ans, j-i+1);
                currentsum = currentsum - arr[i];

                
                i++;
            
            }

            

            
        }

        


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
