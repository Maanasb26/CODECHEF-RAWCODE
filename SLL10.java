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

public class SLL10 {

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

        return  rev(prev, current);
    }

    // Function to check if the given linked list is pallindrome or not 

    boolean checkpallindrome ()
    {
        // return true if it is empty or has only one element 
        if(head ==null || head.next == null)
        {
            return true;
        }

        // Boolean to check the ispallindrome or not 

        boolean ispallindrome = true;

        // boolean to check if the linked list is even or odd 

        boolean even = false;

        if(icount %2==0)
        {
            even = true;
        }

        // find the middle element of the linkedlist 

        Node middlelement = middleindex();

        // find the head of the reverse element 

        Node reversehead = null;

        if(even)
        {
            reversehead = rev(null, middlelement);
        }
        else
        {
            reversehead = rev(null, middlelement.next);
        }

        Node temp1 = head;
        Node temp2 = reversehead;

        while (temp1 != null &&temp2 != null)
        {
            if(temp1.data != temp2.data )
            {
                ispallindrome = false;
            }

            temp1 = temp1.next;
            temp2 = temp2.next;

        }

        return  ispallindrome;

    }

    // function to detect the loop in linked list 

    boolean looppresent ()
    {
        boolean cycle = false;

        Node slow = head ;
        Node fast = head;

        while (fast  != null && fast.next !=null )
        {
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast)
            {
                cycle = true ;
                break;
            }
        }

        return cycle ; 
    }

    // function to detect loop and find the starting node of the loop 
    // when slow and fast meet, reset slow to head of the linked list and move them together 
    // point where they meet is the start of the loop of the linked list 
    // this is floyds cycle detection algorithm 

    Node startloop ()
    {
        Node slow = head;
        Node fast = head ;

        while (fast != null && fast.next != null)
        {
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast )
            {
                slow = head;

                while (slow != fast )
                {
                    slow = slow.next;
                    fast= fast.next;
                }

                return slow; 
            }


            
        }

        return  null;

        
    }

    // function to remove the loop from the linked list 
    // go to one index behind the start index of the loop 
    // set its next to null 

    void removeloop ()
    {

        Node loopindex = startloop();
        Node temp = loopindex;

        if(loopindex == null)
        {
            return;
        }
        else
        {
            while (temp.next != loopindex)
            {
                temp = temp.next;
            }
            temp.next= null;
        }

        
    }

    // Function to find the kth node from the end of the linked list 
    // make a stick ( slow = head and fast = k lenght )
    // move them together 
    // when fast reaches the end of linked list, the slow is automatically present at the kth node from the end in the linked list 

    Node klast (int k)
    {

        if (head == null || head.next == null)
        {
            return null; 
        }
        Node slow = head;
        Node fast = head;

        for(int i =0; i<k; i++ )
        {
            if(fast ==null)
            {
                return null;
            }
            fast = fast.next;
        }

        while (fast != null)
        {
            slow = slow.next;
            fast = fast.next; 
        }

        return slow;

    }


}
