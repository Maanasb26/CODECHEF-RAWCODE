// Transpose of Matrix 
// trick -> transpose [j][i] = arr [i][j]
public class ta5 {
    public static void main (String args [])
    {
        int arr [][] = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };


        //expected output ->
        //.  1 4 7 
        //.  2 5 8
        //.  3 6 9
        //////////////////
     
        // Number of rows 
        int m = arr.length;

        // Number of columns 

        int n = arr[0].length;

        int tr = n;
        int tc = m;

        int Transpose [] [] = new int[tr][tc];

        for(int row =0; row <m; row ++)
        {
            for(int col =0; col<n;col++)
            {
                Transpose[col][row] = arr[row][col];
            }
        }


          for(int row =0; row<tr; row++)
        {
            

            for(int col = 0; col<tc; col++)
            {
               System.out.print (Transpose[row][col]+ " ");
            }

            System.out.println();


        }




    

    }
}
