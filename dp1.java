package DP;
// Fibonacci series using DP -> Memoization and recursion 
import java.util.Arrays;

public class dp1 {

    public static int fibonaccii (int n , int [] dp)
    {
        // base condition
      if(n<=1)
      {
        return n;
      }




        // if the subproblems solution is already present in the dp array then return that solution 
        if(dp[n]!=-1)
        {
            return dp[n];
        }

        // if the solution is not present then put the solution in the dp array and then return it 

        dp[n] =  fibonaccii(n-1,dp) + fibonaccii(n-2,dp);

        return dp[n];
       


    }
    public static void main (String args [])
    {

        // Declare the dp array of size n+1
        int n =25;
        int dp [] = new int[n+1];
        // initialise every array element with minus 1 
        Arrays.fill(dp, -1);
        int ans = fibonaccii(n,dp);
        System.out.println(ans);
    }
}
