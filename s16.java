public class s16 {
    public static String moveallhash (String s1)
    {
        if(s1.isEmpty())
        {
            return null;
        }

        StringBuilder hashes = new StringBuilder();
        StringBuilder others = new StringBuilder();
        for (char ch : s1.toCharArray())
        {
            if(ch == '#')
            {
                hashes.append(ch);
            }
            else{
                others.append(ch);
            }
        }

        return hashes.append(others).toString();

    }
    public static void main(String[] args) {
        String ans = moveallhash("#Placed #Capgemini #11LPA # Maanas Brahme ");
        System.out.println(ans);
    }
}
