// Spiral Print the matrix 
public class ta7 {
    public static void main (String args [])
    {
        int arr [][] = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };


        //expected output -> 1,2,3,6,9,8,7,4,5
     
     
        // Number of rows 
        int m = arr.length;

        // Number of columns 

        int n = arr[0].length;


        int startrow =0;
        int endrow = m-1;
        int startcol = 0;
        int endcol = n-1;

        while(startrow <= endrow && startcol <= endcol)
        {
            // Row wise print left to right 

            for(int col = startcol; col <= endcol; col++)
            {
                System.out.println(arr[startrow][col]);
                
            }
            startrow++;
            // column wise print top to bottom

            for(int row = startrow; row <=endrow; row++)
            {
                System.out.println(arr[row][endcol]);
                
            }
            endcol--;
            // row wise print right to left 

            if (startrow <= endrow) {
                for (int col = endcol; col >= startcol; col--) {
                    System.out.println(arr[endrow][col] + " ");
                }
                endrow--;
            }
            // column wise print bottom to top 

            if (startcol <= endcol) {
                for (int row = endrow; row >= startrow; row--) {
                    System.out.println(arr[row][startcol] + " ");
                }
                startcol++;
            }
        }


        




       

        




    

    }
    }
