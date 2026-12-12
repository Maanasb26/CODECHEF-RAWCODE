package AI;
import java.util.*;

public class a4 {
    public static void main (String args[])
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String arr [] = new String[n];
        sc.nextLine();


        for(int i =0; i< n; i++)
        {
            arr[i] = sc.nextLine();
        }

        HashMap <String, List<String>> map = new HashMap<>();

        for(String word : arr)
        {
            char chararray [] = word.toCharArray();

            Arrays.sort(chararray);

            String sortedkey = new String(chararray);

            if(!map.containsKey(sortedkey))
            {
                map.put(sortedkey, new ArrayList<>());
            }
            
            map.get(sortedkey).add(word);
        }



        List<List<String>> result= new ArrayList<>(map.values());

          System.out.println(result);



    }
}
