package AI;

public class a3 {
    public static void main (String args []){

          int arr [] = {1,2,3,4};
          int result[] = new int[arr.length];

         int currentintex =0;
         int product =1;
         

         for(int i =0;i<arr.length;i++)
         {
            int rightproduct =1;
            int leftproduct =1;

            for(int j = 0; j< i; j++)
            {
                rightproduct = rightproduct * arr[j];
            }

            
            for(int k = i+1; k<arr.length; k++)
            {
                leftproduct = leftproduct * arr[k];

            }
            

            int finalproduct = leftproduct*rightproduct;

            result[i] = finalproduct;
         }


         for(int i =0; i< arr.length; i++)
         {
            System.out.print(result[i] + " ");
         }
         

    }
  

}
