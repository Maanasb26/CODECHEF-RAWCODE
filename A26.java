public class A26 {
    public static void main (String args[])
    {
        int arr [] = {5,8,3,2,10,7};

        int ipose =0;

        for(int i =0; i<arr.length; i++)
        {
            if(arr[i]%2!=0)
            {
                int temp = arr[i];

                for(int j =i; j>ipose;j--)
                {
                    arr[j] = arr[j-1];

                }

                arr[ipose] = temp;
                ipose++;
            }
        }


        for(int i =0; i< arr.length; i++)
        {
            System.out.print(arr[i]+ " ");
        }
    }
}
