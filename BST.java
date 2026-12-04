
class Node 
{
    int data ;
    Node lchild ;
    Node rchild;

    Node (int value)
    {
        this.data = value;
        this.lchild = null;
        this.rchild = null;
    }
}
 class bstfunction
{

    Node root = null;
    int icount = 0;

    int getcount ()
    {
        return  this.icount;
    }


    void insertnode (int ino)
    {
        Node temp = null;
        Node newn = new Node(ino);
        newn.data = ino;
        newn.lchild = null;
        newn.rchild = null;


        // If there are zero nodes 

        if(root == null)
        {
            root = newn;
        }

        else
        {
            temp = root;

            while(true)
            {
                if(ino < temp.data )
                {
                    if(temp.lchild == null)
                    {
                        temp.lchild = newn;
                        break;
                    }

                    temp = temp.lchild;
                }

                else if (ino> temp.data)
                {
                    if(temp.rchild == null)
                    {
                        temp.rchild = newn;
                        break;
                    }
                    temp = temp.rchild;
                }

                else if (ino == temp.data)
                {
                    System.out.println("Dupicate Element Entry Not Permitted ");
                    break;
                }

            }
        }
 
        icount++;
       

    }


    void preorderx() {
        preorder(this.root);
    }

    void preorder(Node root )
    {
        if(root  == null)
        {   
            return ;
        }
            System.out.print(root.data + " ");
            preorder(root.lchild);
            preorder(root.rchild);
    }



    void inorderx() {
        inorder(this.root);
    }

    void inorder(Node root )
    {
        if(root  == null)
        {
            
            return;
        }
            inorder(root.lchild);
            System.out.print (root.data + " ");
            inorder(root.rchild);
    }


     void postorderx() {
        postorder(this.root);
    }

    void postorder(Node root )
    {
        if(root  != null)
        {
           return;
    
        }
         
            postorder(root.lchild);
            
            postorder(root.rchild);

            System.out.print(root.data + " ") ;
    }

    boolean searchelement(int ino )
    {
        boolean present = false;
        Node temp = root;

        while(temp != null)
        {
            if(temp.data == ino)
            {
                present = true;
                break;
            }
            else if (ino< temp.data )
            {
                temp = temp.lchild;

            }
            else if (ino > temp.data )
            {
                temp = temp.rchild;

            }
        }

        return present ;
    }


    int  pc()
    {
       return   parentcount(root);
    }

    int parentcount (Node root )
    {
        int pcount =0;

        if(root == null )
        {
            return 0;
        }


        if(root.lchild != null || root.rchild != null)
        {
            pcount =1 ;
        }

        return pcount + parentcount(root.lchild) + parentcount( root.rchild);

       
        
    }

   int childcount()
   {
        if(root == null)
        {
            return 0;
        }

        return icount-1;
   }

   int lcount()
   {
     return leafcount(root);
   }

   int leafcount(Node root )
   {
        if(root == null)
        {
            return 0;
        }

        int lcount =0;

        if(root.lchild == null && root.rchild == null)
        {
            lcount = 1;
        }

        return lcount + leafcount(root.lchild) + leafcount(root.rchild);
   }
}

public class BST 
{
    public static void main (String args [])
    {
       
        bstfunction t1 = new bstfunction();

        t1.insertnode(10);
        t1.insertnode(5);
        t1.insertnode(20);
        t1.insertnode(30);
        t1.insertnode(1);

        System.out.println("Preorder : ");
        t1.preorderx();
        System.out.println();

        System.out.println("Inorder ");
        t1.inorderx();
        System.out.println();

        if(t1.searchelement(5))
        {
            System.out.println("Element Present ");
        }
        else 
        {
            System.out.println("Element not found ");
        }

        int pcount = t1.pc();

        System.out.println("Number of parent elements in the tree : " + pcount);

        int childcount = t1.childcount();

        System.out.println("Number of Child elements in the tree : " + childcount);

        int leafcount = t1.lcount();
        System.out.println("Number of Leaf elements in the tree : " + leafcount);
        

      
    }
}