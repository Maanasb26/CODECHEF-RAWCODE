class Node 
{
    int data;
    Node next ;

    Node(int value )
    {
        this.data = value; 
        this. next = null;
    }
}

public class SLL5 {

    Node head = null;
    int icount =0;

    // Function to return the number of words 
    int count() {
        return  icount;
    }

    // function to display the linked list 

    void display()
    {
        Node temp = head;

        while (temp != null)
        {
            System.out.println();
             System.out.print("| " + temp.data + " | -> ");
             temp = temp.next;
        }

        System.out.println("null");
    }

    // function to insert node at the first position of the linked list 

    void insertFirst (int ino)
    {
        Node newn = new Node(ino);
       

        if(head == null)
        {
            head = newn;
        }
        else
        {
            newn.next = head;
            head = newn;
        }

        icount++;


    }

    // function to insert last 

    void insertLast (int ino )
    {
        Node newn = new Node(ino);
        Node temp = head;

        if(head == null)
        {
            head = newn;
        }
        else
        {
            while (temp.next != null)
            {
                temp = temp.next;
            }

            temp.next = newn;
        }

        icount++;

        
    }

    // function to insert a node at n position 

    void insertAtPos(int ipose, int ino)
    {
        Node newn = new Node(ino);
        Node temp = head;

        if(ipose < 0 || ipose > icount + 1)
        {
            System.out.println("Invalid ");
            return;
        }

        else if(ipose == 0 )
        {
            insertFirst( ino);
        }

        else if(ipose == icount )
        {
            insertLast(ino);
        }

        else
        {
            for (int i =1; i<ipose-1; i++)
            {
                temp = temp.next;
            }

            newn.next = temp.next;
            temp.next = newn;
            icount++;

        }

        

    }


    // function to delete the first element of the linked list 

    void deleteFirst()

    {
        if(head == null)
        {
            return ;
        }
        else if(head.next ==null)
        {
            head = null;
        }
        else
        {
            head = head.next;
        }

        icount--;
    }

    // function to delete the last element of the linked list 

    void deleteLast ()
    {
        Node temp = head;


        if (head == null) {
            return;
        } else if (head.next == null) {
            head = null;
        } 
        else 
        {
            while (temp.next.next != null)
            {
                temp = temp.next;
            }

            temp.next = null;
        }

        icount--;
    }

    // function to delete the element at any position in the linked list 

    void deleteAtPos(int ipose)
    {
        Node temp = head;

        if(ipose < 0|| ipose >= icount )
        {
            System.out.println("Invalid ");
            return;
        }

         else if(ipose ==0 )
        {
            deleteFirst();
        }

        else if(ipose == icount - 1)
        {
            deleteLast();
        }

        else
        {
            for(int i =0; i<ipose-1; i++)
            {
                temp = temp.next;
            }

            temp.next = temp.next.next;
            icount--;

        }

        


    }


    // function to check the middle point of a linked list 

    Node middleindex ()
    {
        // edge case 
        if (head == null || head.next == null)
        {
            return  head;
        }

        Node temp = head;

        Node fast = head;
        Node slow = head; 

        while (fast != null &&  fast.next != null)
        {
            fast = fast.next.next;
            slow = slow.next;
        }


        return  slow;
    }

    // function to reverse the linked list 

    void reverselist ()
    {
        Node current = head;
        Node prev = null;
        Node forward = head;

        while (current != null)
        {
            forward = current.next;
            current.next = prev;
            prev = current;
            current = forward;

        }

        head = prev;
    }


    // function to reverse the linked list in java using recursion 

    Node rev (Node prev, Node current)
    {
        if(current == null)
        {
            return prev;
        }
        

        Node forward = current.next;
        current.next = prev;
        prev = current;
        current = forward;

        

        return rev(prev, current);

    }

    // Check Pallindrome code 

    boolean pallindrome()
    {

        if(head == null || head.next == null)
            {
                return true;
            }
        // Boolean 
        boolean ispallindrome = true;

        // Find the middle point of the Linked list 
        Node secondhalf = middleindex();


        // boolean checkeven 

        boolean even = false;
        if(icount %2 == 0)
        {
            even = true;
        }
        
        // reverse the second half of the lineked list and store its heas in the reversed head 
        
        Node reversedHead;
         if(even)
         {
             reversedHead = rev(null,secondhalf);
         }
         else
         {
             reversedHead = rev(null,secondhalf.next);

         }

        
        Node temp1 = head;
        Node temp2 = reversedHead;

        while (temp1 != null && temp2 != null)
        {
            if(temp1.data != temp2.data){
                ispallindrome = false;
                break;
            }
            
            temp1 = temp1.next;
            temp2= temp2.next;
        }

        return ispallindrome;
    }

}
