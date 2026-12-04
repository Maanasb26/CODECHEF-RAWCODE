// Implementation of graph 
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
}

public class G1 
{
    public static void main (String args [])
    {
        graph g = new graph(4);
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 2);
        g.addEdge(2, 3);
        
        g.printGraph();
    }
}
