public class A27 {
    public static void main (String args [])
    {
        int arr [] = { -8 ,-3, -11, -2, -7};
        int currentsume = arr[0];
        int bestsum = arr[0];

        for(int i =0; i< arr.length; i++)
        {
            currentsume = currentsume + arr[i];

            if(currentsume<0)
            {
                currentsume =0;
            }

            bestsum = Math.max(currentsume, bestsum);
        }

        System.out.println(bestsum);
    }
}
