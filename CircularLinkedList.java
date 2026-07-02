class Node
{
    int data;
    Node next;
    Node(int data)
    {
        this.data=data;
        this.next=null;
    }
}
class CLL
{
    Node head;
    void printList()
    {
        if(head!=null)
        {
            Node curr=head;
            do
            {
                System.out.print(curr.data+" ");
                curr=curr.next;
            }while(curr!=head);
        }
        System.out.println();
    }
    void addFirst(int data)
    {
        Node newNode=new Node(data);
        if(head==null)
        {
            head=newNode;
            head.next=head;
        }
        else
        {
            Node curr=head.next;
            while(curr.next!=head)
            {
                curr=curr.next;
            }
            curr.next=newNode;
            newNode.next=head;
            head=newNode;
        }
        }
        void addEff(int data)
        {
            Node newNode=new Node(data);
            if(head==null)
            {
                head=newNode;
                head.next=head;
            }
            else
            {
                newNode.next=head.next;
                head.next=newNode;
                int temp=newNode.data;
                newNode.data=head.data;
                head.data=temp;
            }
        }

        void addLast(int data)
        {
            Node newNode=new Node(data);
            if(head==null)
            {
                head=newNode;
                head.next=head;
            }
            else
            {
                newNode.next=head.next;
                head.next=newNode;
                int temp=newNode.data;
                newNode.data=head.data;
                head.data=temp;
                head=head.next;
            }
        
        }
        void removeFirst()
        {
            if(head==null)
            {
                
            }
            else if(head.next==head)
            {
                head=null;
            }
            else if(head.next!=head)
            {
                int temp=head.next.data;
                head.next.data=head.data;
                head.data=temp;
                head.next=head.next.next;
            }
            
        }
        void removeLast()
        {
            if(head==null)
            {

            }
            else if(head.next==head)
            {
                Node curr=head.next;
                while(curr.next!=head)
                {
                    curr=curr.next;
                }
                curr.next=head;
            }
        }
}


public class CircularLinkedList {
    public static void main(String[] args) 
    {
        CLL cll=new CLL();
        cll.addFirst(10);
        cll.addFirst(20);
        cll.addEff(30);
        cll.addLast(40);
        cll.addLast(50);
        cll.printList();
        cll.removeLast();
        cll.printList();

    }
    
}
