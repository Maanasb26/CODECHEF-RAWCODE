// Wave Print the matrix 
public class ta4 {
    public static void main (String args [])
    {
        int arr [][] = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };


        //expected output -> 1,4,7,8,5,2,3,6,9
        // Number of rows 
        int m = arr.length;

        // Number of columns 

        int n = arr[0].length;

        // Rowsum 

        for(int col =0; col<n; col++)
        {
            
            // If the index is even column then print the rows from top to down 
            if(col % 2 == 0)
            {
                for(int row =0; row<m;row++)
                {
                    System.out.print (arr[row][col] + " ");
                }
            }

            // if the index of column is odd then print the rows from bottom to up 
            else
            {
                for(int row = m-1; row >=0; row --)
                {
                    System.out.print (arr[row][col] + " ");
                }
            }
            

        }

       


    }
}
