/* Implementation of stack using linked list */
/* Custom exception for stack underflow */
/* all methods are 0(1) */
class StackUnderflowException extends RuntimeException
{
    public StackUnderflowException()
    {
        super("Stack is empty");
    }
}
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
class Stack
{
    Node top;
    public Stack()
    {
        top=null;
    }
    public void push(int data)
    {
        Node newNode=new Node(data);
        newNode.next=top;
        top=newNode;

    }
    public void pop() throws StackUnderflowException
    {
        if(top==null)
        {
            throw new StackUnderflowException();
        }
        int element=top.data;
        top=top.next;
        System.out.println("Popped element: " + element);
    }
    public void printlist()
    {
        Node curr=top;
        while(curr!=null)
        {
            System.out.print(curr.data+" ");
            curr=curr.next;
        }
        System.out.println();
      
    }
    public int peek() throws StackUnderflowException
    {
        if(top==null)
        {
            throw new StackUnderflowException();
        }
        return top.data;
    }
    public boolean isEmpty()
    {
        return top==null;
    }
}
public class StackUsingLinkedList 
{
    public static void main(String args[]) throws StackUnderflowException
    {
        Stack s=new Stack();
        s.push(10);
        s.push(20);
        s.push(30);
        s.printlist();
        System.out.println("Top element: " + s.peek());
        s.pop();
        s.pop();
         System.out.println("Top element: " + s.peek());
         s.pop();
        System.out.println("Is stack empty? " + s.isEmpty());
    }
    
}
