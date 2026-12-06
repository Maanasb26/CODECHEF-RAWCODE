//Print the matrix 
public class ta3 {
    public static void main (String args [])
    {
        int arr [][] = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };

        // Number of rows 
        int m = arr.length;

        // Number of columns 

        int n = arr[0].length;



        for(int row =0; row<m; row++)
        {
            

            for(int col = 0; col<n; col++)
            {
               System.out.print (arr[row][col]+ " ");
            }

            System.out.println();


        }

       


    }
}
