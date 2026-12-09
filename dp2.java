package DP;

import java.util.Arrays;

public class dp2 {
    public static int f (int N)
    {
        int n =N;

        if(n<=1)
        {
            return n;
        }
        // DP array 
        int dp [] = new int[n+1];

        // Initialise the array 
        Arrays.fill(dp,-1);

        // base case 
        dp[0] = 0;
        dp[1] =1;

        // looping 

        for(int i =2; i<=n;i++)
        {
            dp[i] = dp[i-1] + dp[i-2];
        }

        return dp[n];


    }

    public static void main (String args [])
    {
        int ans = f(5);
        System.out.println(ans);
    }
}
