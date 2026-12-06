// Breadth first search -> Go to the first visited neighbour 
import java.util.*;
class graph 
{
    // Number of vertices is the characteristics of the class 

    int vertex; 

    // we will use an Arraylist to store adjacent nodes 

    ArrayList < ArrayList <Integer>> list ;

    // define the constructor to initiate the node value 
    public graph (int vertex)
    {
        this.vertex = vertex;
        list = new ArrayList<>();

        // Inititalise the empty arraylist for each vertex 
        // for 0th index added a new arraylist 
        // for 1st index added a new arraylist 
        // and so on until nth index 
        for(int i =0; i<vertex; i++)
        {
            list.add(new ArrayList<>());
        }
    }

    // function to add the edge 
    // in list we can get internal arraylist of index u and add v  to its list 
    // and at the same time we can get arraylist of v and add u to its list 

    void addEdge(int u, int v )
    {
        list.get(u).add(v);
        list.get(v).add(u);
    }

    // fucntion to print the graph 

    void printGraph() {
        for (int i = 0; i < vertex; i++) {
            System.out.println("Vertex " + i + " is connected to: " + list.get(i));
        }
    }



    public void BFS (int startnode )
    {
        // Boolean array of size same as the number of vertex to make sure it is visited or not 

        boolean [] visited = new boolean[5] ;

        // Queue (FIFO) to make sure you visit the node you discover first 

        Queue <Integer> q = new LinkedList<>();

        // inititlise with the start node and make its boolean true 
        visited[startnode] = true;
        // add that element to the queue
        q.add(startnode);


        // run the loop while the queue is not empty 
        while (!q.isEmpty())
        {

            // make the top element of the queue and store it into current 
            int current = q.poll();
            // print that element -> since its the first and the starting node of the queue
            System.out.print(current +" ");

            // now check each and every element of arraylist that contains the adjacent neighbours of the current vertex 
            for(int adjacent : list.get(current))
            {
                // if the node is not visited then only 
                if(!visited[adjacent])
                {
                    // first put the adjacent element in the visited node and make its boolean value true 
                    visited[adjacent] = true;

                    // add that very element in the queue (it getts added at the back or end of queue
                    //  so that the element that is first to check (poll) remains intact )
                    q.add(adjacent);
                }
            }
        }



    }
}

public class G2
{
    public static void main (String args [])
    {
        graph g = new graph(4);
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 2);
        g.addEdge(2, 3);
        
        g.printGraph();

        System.out.println();
        System.out.println("BFS Graph traversal ");

        g.BFS(0);
    }
}
