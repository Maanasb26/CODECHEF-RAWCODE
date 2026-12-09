public class s28 {
    public static void main (String args [])
    {
        // minimum size subarray sum 

        int arr [] = {2, 3, 1, 2, 4, 3};
        int k =7;

        int i =0;
        int j =0;

        int min = Integer.MAX_VALUE;
        int current = 0;

        while (j<arr.length)
        {
            current = current + arr[j];

            while (current>= k)
            {
                min = Math.min(min, j-i+1);
                current = current- arr[i];
                i++;
            }

            
            j++;
        }

        System.out.println(min);
    }
}
