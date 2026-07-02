class Node
{
    int data;
    Node prev;
    Node next;
    Node(int data)
    {
        this.data=data;
        this.prev=null;
        this.next=null;
    }
}
class DD
{
    Node head;
    Node tail;
    void printReverse()
    {
        Node curr=tail;
        while(curr!=null)
        {
            System.out.print(curr.data+"->");
            curr=curr.prev;
        }
        System.out.print("null");
    }
    void printList()
    {
        Node curr=head;
        while(curr!=null)
        {
            System.out.print(curr.data+"->");
            curr=curr.next;
        }
        System.out.print("null");
    }
    void add(int data)
    {
        Node newNode=new Node(data);
        if(head==null)
        {
            head=newNode;
            tail=newNode;
        }
        else
        {
            tail.next=newNode;
            newNode.prev=tail;
            tail=newNode;
        }
    }
    void addFirst(int data)
    {
        Node newNode=new Node(data);
        if(head==null)
        {
            head=newNode;
            tail=newNode;
        }
        else
        {
            newNode.next=head;
            head.prev=newNode;
            head=newNode;
        }
    }
    void addAtIndex(int index,int data)
    {
        try
        {
            if(index==0)
            {
                addFirst(data);
                return;
            }
            Node newNode=new Node(data);
            Node curr=head;
           int count=0;
            while(count<index-1)
            {
                curr=curr.next;
                count++;
            }
            curr.next.prev=newNode;
            newNode.next=curr.next;
            curr.next=newNode;
            newNode.prev=curr;
        }
        catch(Exception e)
        {
            System.out.println("Index out of bounds");
        }
    }
    void addAll(int[] arr)
    {
        for(int i=0;i<arr.length;i++)
        {
            add(arr[i]);
        }
    }
    void removeFirst()
    {
        if(head==null)
        {
            System.out.println("List is empty");
            return;
        }
        else if(this.head.next==null)
        {
            head=null;
            tail=null;
        }
        else if(this.head.next!=null)
        {
            Node curr=head;
            head=head.next;
            head.prev=null;
            curr.next=null;
        }
    }
    void removeLast()
    {
        if(head==null)
        {
            System.out.println("List is empty");
            return;
        }
        else if(this.head.next==null)
        {
            head=null;
            tail=null;
        }
        else if(this.head.next!=null)
        {
            Node curr=tail;
            tail=tail.prev;
            tail.next=null;
            curr.prev=null;
        }
    }
    void indexOf()
    {

    }
    void lastIndexOf()
    {

    }
    void size()
    {
        
    }
}


public class DoublyLinkedList {
    public static void main(String[] args) {
        DD dll=new DD();
        dll.add(10);
        dll.add(20);
        dll.add(30);
    //     dll.addFirst(5);
    //     dll.addAtIndex(2,15);
    //     System.out.println(dll.head.data);
    //     System.out.println(dll.tail.data);
    //     dll.printList();
    //     System.out.println();
    //     dll.printReverse();
    //     int arr[]={40,50,60};
    //     dll.addAll(arr);
    //     System.out.println();
    //    dll.printList();   
    dll.removeFirst();
    dll.printList();
    }
    
}
