
class Node
{
    int data;
    
    Node next;
    
    public Node(int data)
    {
        this.data = data;
        this.next = null;
    }
}
class LL
{
    Node head;
  public void printList()
    {
        Node curr=head;
        while(curr!=null)
        {
            System.out.print(curr.data+"->");
            curr=curr.next;
        }
        System.out.print("null");
    }
    public void addLast(int data)
    {
        Node newNode=new Node(data);
        if(head==null)
        {
            head=newNode;
            return;
        }
        Node curr=head;
        while(curr.next!=null)
        {
            curr=curr.next;
        }
        curr.next=newNode;
    }
    public void addFirst(int data)
    {
        Node newNode=new Node(data);
        if(head==null)
        {
            head=newNode;
            return;
        }
        newNode.next=head;
        head=newNode;
    }
    public void addAtIndex(int index,int data)
    {
        
       try
       {
         if(index==0)
        {
            addFirst(data);
            return;
        }
      else
      {
        Node newNode=new Node(data);
        Node curr=head;
        int count=0;
       while(count<index-1)
       {
        curr=curr.next;
        count++;
       }
       newNode.next=curr.next;
       curr.next=newNode;
      }

       }
       catch(NullPointerException e)
       {
        throw new IndexOutOfBoundsException("Index is out of bounds");
       }
    }
    public void addAll(int[] arr)
    {
        for(int ele:arr)
        {
            addLast(ele);
        }
    }
    public void removeFirst()
    {
        
        // no element in the list
        if(head==null)
        {
            return;
        }
        // only one element in the list
        else if(head.next==null)
        {
            head=null;
        }
        // more than one element in the list
        else if(head.next!=null)
        {
            Node curr=head;
            head=head.next;
            curr.next=null;
        }
    }
    public void removeLast()
    {
        Node curr=head;
        // no element in the list
        if(head==null)
        {
            return;
        }
        // only one element in the list
        else if(head.next==null)
        {
            head=null;
        }
        // more than one element in the list
        else if(head.next!=null)
        {
            while(curr.next.next!=null)
            {
                curr=curr.next;
            }
            curr.next=null;
        }
    }
    public void indexOf(int element)
    {
        Node curr=head;
        int index=0;
        while(curr!=null)
        {
            if(curr.data==element)
            {
                System.out.println("Element found at index: "+index);
                return;
            }
            curr=curr.next;
            index++;
        }
        System.out.println("Element not found");
    }
    public void lastIndexOf(int element)
    {
        Node curr=head;
        int index=-1;
        int currentIndex=0;
        while(curr!=null)
        {
            if(curr.data==element)
            {
                index=currentIndex;
            }
            curr=curr.next;
            currentIndex++;
        }
        if(index!=-1)
        {
            System.out.println("Last occurrence of element found at index: "+index);
        }
        else
        {
            System.out.println("Element not found");
        }
    }
    public void size()
    {
        Node curr=head;
        int count=0;
        while(curr!=null)
        {
            count++;
            curr=curr.next;
        }
        System.out.println("Size of the list: "+count);
    }
}
public class LinkedList{
  
    public static void main(String[] args)
    {
    
        LL list = new LL();
        // list.addLast(10);
        // list.addLast(20);
        // list.addLast(30);
        // list.addFirst(5);
        // list.addFirst(40);
        // list.addAtIndex(2, 25);
        int ar[]={1,2,3,4,5,2,2,3};
        list.addAll(ar);
        list.indexOf(3);
        list.lastIndexOf(30);
        list.size();
        list.printList();
    }
}