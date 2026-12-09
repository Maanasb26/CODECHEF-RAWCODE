public class A28 {
    public static void main (String args [])
    {
        int arr [] = {1,3,-1,5,3,6};
        int k = 3;

        int i =0;
        int j =0;

        int max = arr[0];
        int current = arr[0];

        while (j<arr.length)
        {
            current = arr[j];

            if(j-i+1==k)
            {
                max = Math.max(max, current);
            System.out.println(max);

               
                i++;
            }

            
            

             
            

            j++;


        }
        
    }
}
