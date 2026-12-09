public class s29 {
    public static void main (String args [])
    {
        // Maximum number of consecutive ones after flipping at most K zeroes

        int i =0; 
        int j =0;
        int zerocunt =0;
        int maxcount = 0;
        int k =2 ;

        int arr [] = {1, 1, 0, 0, 1, 1, 1, 0};

        while (j<arr.length)
        {
            if(arr[j]==0)
            {
                
               
                zerocunt++;
            }

            while (zerocunt>k)
            {

               if(arr[i]== 0)
               {
                    zerocunt--;
               }
                i++;
            }

            maxcount = Math.max(maxcount, j-i+1);
             j++;
        }

       System.out.println(maxcount);
    }



    

}
