// remove duplicates from sorted array 
public class A32 {
    public static void main (String args [])
    {   
        int arr [] = { 1,1,2,2,3};

       int i =0;
       int j =0;

       for(j =1; j<arr.length; j++)
       {
            if(arr[j]!=arr[i])
            {
                 i++;
                arr[i]= arr[j];
               
            }
       }

       for(int k =0; k<i+1; k++)
       {
        System.out.println(arr[k]);
       }


       
    }
}