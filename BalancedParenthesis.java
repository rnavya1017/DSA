class StackUnderflowException extends RuntimeException
{
    public StackUnderflowException()
    {
        super("Stack is empty");
    }
}
class Node2
{
    int data;
    Node2 next;
    Node2(int data)
    {
        this.data=data;
        this.next=null;
    }
}
class Stack1
{
    Node2 top;
    public Stack1()
    {
        top=null;
    }
    public void push(int data)
    {
        Node2 newNode=new Node2(data);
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
        Node2 curr=top;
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
    public void isBalanced(String s) throws StackUnderflowException
    {
        Stack1 stack=new Stack1();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(ch=='(' || ch=='{' || ch=='[')
            {
                stack.push(ch);
            }
            else if(ch==')' || ch=='}' || ch==']')
            {
                if(stack.isEmpty())
                {
                    System.out.println("The expression is not balanced");
                    return;
                }
                char top=(char) stack.peek();
                if((ch==')' && top=='(') || (ch=='}' && top=='{') || (ch==']' && top=='['))
                {
                    stack.pop();
                }
                else
                {
                    System.out.println("The expression is not balanced");
                    return;
                }
            }
        }
        if(stack.isEmpty())
        {
            System.out.println("The expression is balanced");
        }
        else
        {
            System.out.println("The expression is not balanced");
        }
    }
}

class BalancedParenthesis
{
    public static void main(String args[])
    {
        String expression="({]})";
        Stack1 stack=new Stack1();
        stack.isBalanced(expression);
    }
    
}