public class Queue {
    private int capacity;
    private int rear;
    private int front;
    private int[] array;
    private Node[] array1;
    private int size;
    class Node{
        int data;
        int priority;
        public Node(int data,int priority)
        {
            this.data=data;
            this.priority=priority;
        }
    }
    public Queue(int capacity)
    {
        this.capacity = capacity;
        this.array = new int[capacity];
        this.array1 = new Node[capacity];
        this.front = -1;
        this.rear = -1;
        this.size = 0;
    }
    //linear queue implementation
    public void enqueue(int item)
    {
        if(rear==capacity-1)
        {
            System.out.println("Queue overflow");
        
       }
       if(front==-1)
       {
        front=0;
        rear=0;
        array[rear] = item;
        size++;
       }
       else{
        array[++rear] = item;
        size++;
    }}
    //circular queue implementation
    public void cirenqueue(int item)
    {
        if((rear+1)%capacity==front)
        {
            System.out.println("Queue overflow");}
         if(front==-1)
            {
                front=0;
                rear=0;
                array[rear] = item;
                size++;
            }
            else{
                rear=(rear+1)%capacity;
                array[rear] = item;
                size++;
            }   
       
}
//enqueue from front
public void enquefromfront(int item)
{
    if((rear+1)%capacity==front)
    {
        System.out.println("Queue overflow");
        return;
    }if(front==-1)
    {
        front=0;
        rear=0;
        array[front] = item;
    }
    else{
        front=(front-1+capacity)%capacity;
        array[front] = item;
    }

}
//enquee in priority queue
public void priorityEnqueue(int item,int priority)
{
    if(rear==capacity-1)
    {
        System.out.println("Queue overflow");
        return;
    }
    Node newNode=new Node(item,priority);
    if(front==-1)
    {
        front=0;
        rear=0;
        array1[rear] = newNode;
    }
    else{
        array1[++rear] = newNode;
    }
    
}
    public int dequeue()
    {
        if(front==-1||front>rear)
        {
            System.out.println("Queue underflow");
            return -1;
        }
        else{
            int item=array[front++];
            size--;
            return item;
        }
    }
    //circular queue implementation
    public int cirdequeue()
    {
        if(front==-1)
        {
            System.out.println("Queue underflow");
            return -1;
        }
        else{
            int item=array[front];
            if(front==rear)
            {
                front=-1;
                rear=-1;
            }
            else{
                front=(front+1)%capacity;
            }
            size--;
            return item;
        }
    }
    public void dequefromrear()
    {
        if(front==-1)
        {
            System.out.println("Queue underflow");
            return;
        }
        else{
            int item=array[rear];
            rear=(rear-1+capacity)%capacity;
            System.out.println("Dequeued from rear: " + item);
        }
        
    }
    public void priorityDequeue()
    {
        if(front==-1)
        {
            System.out.println("queue is empty ");
            return;
        }
        if(front==rear)
        {
            System.out.println("Dequeued: " + array1[front].data);
            front=-1;
            rear=-1;
            return;
        }else
        {
            int highestPriorityIndex=front;
            for(int i=front;i<=rear;i++)
            {
                if(array1[i].priority<array1[highestPriorityIndex].priority)
                {
                    highestPriorityIndex=i;
                }

            }
            System.out.println("Dequeued: " + array1[highestPriorityIndex].data);
            for(int i=highestPriorityIndex;i<rear;i++)
            {
                array1[i] = array1[i+1];
            }
            rear--;
        }
    }
    public int peek()
    {
        if(front==-1||front>rear)
        {
            System.out.println("Queue is empty");
            return -1;
        }
        else{
            return array[front];
        }
    }
    public boolean isEmpty()
    {
        return front==-1||front>rear;
    }
    public boolean isFull()
    {
        return rear==capacity-1;
    }
    public void display()
    {
        if(front==-1||front>rear)
        {
            System.out.println("Queue is empty");
        }else{
            for(int i=front;i<=rear;i++)
            {
                System.out.println(array[i] + " " );
            }
        }
}
public static void main(String[] args) {
    System.out.println("Queue implementation in Java");
    Queue queue=new Queue(5);
    queue.enqueue(1);
    queue.enqueue(2);
    queue.enqueue(3);
    queue.enqueue(4);
    queue.enqueue(5);
    queue.display();
    System.out.println("Dequeue: " + queue.dequeue());
    System.out.println("Peek: " + queue.peek());
    System.out.println("Is empty: " + queue.isEmpty());
    System.out.println("Is full: " + queue.isFull());

}
}


    