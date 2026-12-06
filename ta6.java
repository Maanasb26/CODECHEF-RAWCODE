// Rotate the matrix by 90 degree 
// trick -> Matrix A -> Transpose The Matrix -> Reverse each row of the mattrix 
// reversing the row means swaping the column elments from start to end using two pointer method 
public class ta6 {
    public static void main (String args [])
    {
        int arr [][] = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };


        //expected output ->
        //.  7 4 1 
        //.  8 5 2 
        //.  9 6 3
        //////////////////
     
        // Number of rows 
        int m = arr.length;

        // Number of columns 

        int n = arr[0].length;

        // Transpose the matrix 

        for(int row =0; row<m; row ++)
        {
            for(int col =row+1; col < n; col ++) 
            {
                int temp = arr[row][col];
                arr[row][col] = arr[col][row];
                arr[col][row] = temp;

            } 
        }

        // Reverse every single row 


        for(int row =0; row <m; row ++)
        {
            int colstart =0;
            int colend = n-1;

            while (colstart <= colend)
            {
                int temp = arr[row][colstart];
                arr[row][colstart] = arr[row][colend];
                 arr[row][colend] = temp;

                 colstart++;
                 colend--;

            }
        }

         for(int i =0; i<m; i++)
        {
            

            for(int j = 0; j<n; j++)
            {
               System.out.print (arr[i][j]+ " ");
            }

            System.out.println();


        }



       

        




    

    }
}
