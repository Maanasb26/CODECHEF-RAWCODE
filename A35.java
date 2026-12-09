public class A35 {
    public static int maxsum (int [] arr , int k )
    {
        int maxsum =0;

        int i =0; 
        int j =0;
        int current =0;

        while (j<arr.length)
        {   
            current = current+ arr[j];

            if(j-i+1==k)
            {
                maxsum = Math.max(maxsum, current);
                current = current - arr[i];
                i++;
            }

            j++;

            
        }
        return maxsum;
    }
    public static void main (String args [])
    {
        // maximum sum of subarray of size k

        int arr[] = {2, 1, 5, 1, 3, 2};
        int k = 3;

        // expected output -> 9 

        int ans = maxsum(arr, k);
        System.out.println(ans);


    }
}
