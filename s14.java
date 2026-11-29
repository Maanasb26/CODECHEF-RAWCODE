// find the maximum sum of distinct subbaray window without duplicates 
// int arr = {1,5,4,2,9,9,9}
// lenght of the window = 3 
// output -> 15
import java.util.*;
public class s14 {
    public static int sum(int arr[], int n, int k)
    {
        int currentsum =0;
        int maxsum =0;
        int i =0;
        int j =0;


        HashMap <Integer, Integer > map = new HashMap<>();

        while (j<n)
        {
            currentsum = currentsum + arr[j];
            map.put(arr[j], map.getOrDefault(arr[j],0)+1);

            if(j-i +1 ==k)
            {

                if(map.size() ==k){
                    maxsum = Math.max(maxsum, currentsum);
                }
                
                
                
                currentsum = currentsum - arr[i];

                map.put(arr[i], map.get(arr[i])-1);
                
                if(map.get(arr[i])==0)
                {
                    map.remove(arr[i]);
                }

                i++;
            }

            j++;

        

        }
       
        return maxsum;
    }

    public static void main (String args [])
    {
        int arr []= {1,5,4,2,9,9,9};
        int n = arr.length;
        int k = 3;

        int solution = sum(arr,n,k);

        System.out.println("Maximum solution : "+ solution );


    }
}
