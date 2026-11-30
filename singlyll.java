class Node {
    int data;
    Node next;

    Node (int value){
        this.data = value;
        this.next = null;
    }
}

class SinglyLinkedList
{
    Node head = null;
    int icount =0;

    int count(){
        return icount;
    }

    void display(){
        Node temp = head;
        while(temp!= null){
            System.out.print("| " + temp.data + " | -> ");
            temp=temp.next;
        }
         System.out.println("NULL");
    }


    void insertFirst(int ino){
        Node newn = new Node(ino);
        newn.next = null;

        if(head == null){
            head = newn;
        }
        else{
            newn.next = head;
            head = newn;
        }

        icount++;
    }

    void insertLast(int ino){
        Node newn = new Node (ino);
        
        if(head== null){
            head = newn;
        }
        else{
            Node temp = head;
            while(temp.next != null){
                temp = temp.next;
            }

            temp.next = newn;
        }
        icount++;
    }

    void insertAtPos(int ino, int ipos)
    {
        int counter = count();

        if(ipos <1 || ipos > counter+1 )
        {
            System.out.println("Invalid ");
            return;
        }

        if(ipos ==1 ){
            insertFirst(ino);
        }
        
        if (ipos == counter+1){
            insertLast(ino);
        }
        else {
            Node temp = head;
            Node newn = new Node(ino);
            for(int i=1; i<ipos-1;i++){
                temp = temp.next;
            }
            newn.next = temp.next;
            temp.next = newn;

        }
        icount++;
    }

    public void deleteFirst() {
        if (head == null) {
            return;
        } else if (head.next == null) {
            head = null; // Java Garbage Collector handles memory deallocation automatically
        } else {
            head = head.next;
        }
    }

    public void deleteLast() {
        if (head == null) {
            return;
        } else if (head.next == null) {
            head = null;
        } else {
            Node temp = this.head;
            while (temp.next.next != null) {
                temp = temp.next;
            }
            temp.next = null;
        }
    }

    public void deleteAtPos(int pos) {
        int icount = count();

        if (pos < 1 || pos > icount) {
            System.out.println("Invalid");
            return;
        }

        if (pos == 1) {
            deleteFirst();
        } else if (pos == icount) {
            deleteLast();
        } else {
            Node temp = head;
            for (int i = 0; i < pos - 2; i++) {
                temp = temp.next;
            }
            temp.next = temp.next.next;
        }

        
    }

     
}

public class singlyll {

    public static void main(String[] args) {
        int iret =0;
        SinglyLinkedList list = new SinglyLinkedList();
        list.insertFirst(11);
        list.insertFirst(10);
        list.insertFirst(9);
        list.insertLast(12);
        list.insertAtPos(13, 5);
        iret = list.count();

        list.display();
        System.out.println(iret);


    }

}



