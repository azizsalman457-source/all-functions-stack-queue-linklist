public class Stack {
    private int capacity;
    private int[] array;
    private int top;
    public Stack(int capacity) {
        this.capacity = capacity;
        this.array = new int[capacity];
        this.top = -1;
    }
  //now write the methods
  // lets go for the push first 
public void push(int item)
{
    if(top == capacity-1)
    {
        System.out.println("Stack overflow");
        return;
    }else{
        array[++top] = item;
    }
}
// now the pop method
public int pop()
{
    if(top==-1)
    {
        System.out.println("Stack underflow");
        return -1;
    }else{
        return array[top--];
    }
}
public int peek()
{
    if(top==-1)
    {
        System.out.println("Stack is empty");
        return -1;
    }else{
        return array[top];
    }
    
}
public boolean isEmpty()
{
    return top==-1;
}
public boolean isFull()
{
    return top==capacity-1;
}
public void display()
{
    if(top==-1)
    {
        System.out.println("Stack is empty");
    }else{
        for(int i=top;i>=0;i--)
        {
            System.out.println(array[i] + " " );
        }
    }
}
public static void main(String[] args) {
    System.out.println();
    Stack stack=new Stack(5);
    stack.push(1);
    stack.push(2);
    stack.push(3);
    stack.push(4);
    stack.push(5);
    System.out.println("Top element: " + stack.peek());
    System.out.println("poped element: " + stack.pop());
    System.out.println("Top element: " + stack.peek());
}
}
