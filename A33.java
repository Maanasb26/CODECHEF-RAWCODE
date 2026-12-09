// Maximum container problem 
public class A33 {
    public static void main (String args [])
    {
        int arr []={ 210,6,3,8,211,2};

        int left =0;
        int right = arr.length-1;

        int max = 0;

        while (left < right )
        {
            int width = right-left;
            int minheight = Math.min(arr[left], arr[right]);
            int current = width * minheight;

            max = Math.max(max, current);

            if(arr[left]<arr[right])
            {
                left++;
            }
            else
            {
                right--;
            }


        }

        System.out.println(max);




    }
}
