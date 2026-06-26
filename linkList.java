public class linkList {
    Node head;
    public linkList()
    {
        this.head=null;
}
public void insertAtStart(int data)
{
    Node newNode=new Node(data);
    if(head==null)
    {
        newNode.next=null;
        head=newNode;
        return;

    }else
    {
        newNode.next=head;
        head=newNode;
    }

}
public void insertAtEnd(int data)
{
    Node newNode=new Node(data);
    if(head==null)
    {
        head=newNode;
        newNode.next=null;
        return;
    }
    else{
        Node temp=head;
        while(temp.next!=null)
        {
            temp=temp.next;
        }
        temp.next=newNode;
    }
}
public void delteAtStart()
{
    if(head==null)
    {
        System.out.println("List is empty");
        return;
    }else{
        head=head.next;
    }
}
public void delteAtEnd()
{
    if(head==null)
    {
        System.out.println("List is empty");
        return;
    }
    if(head.next==null)
    {head=null;
        return;
    }
    else{
        Node curr=head;
        Node prev=null;
        while(curr.next!=null)
        {
           prev=curr;
              curr=curr.next;
        }
        prev.next=null;
        
    }
}
public void insertAtPosition(int data,int position)
{
    Node newNode=new Node(data);
    if(position==1)
    {
        newNode.next=head;
        head=newNode;
        return;
    }
    if(head==null)
    {
        System.out.println("list is empty");
        return;
    }
    else{
        Node temp=head;
        for(int i=1;i<position-1;i++)
        {
            if(temp.next==null)
            {
                System.out.println("position is out of bounds");
                return;
            }
            temp=temp.next;
        }
        newNode.next=temp.next;
        temp.next=newNode;
    }
}
public void deleteAtPosition(int position)
{
    if(head==null)
    {
        System.out.println("linklist is already empty");
        return;
    }
    if(head.next==null)
    {
        head=null;
        return;
    }
    if(position==1)
    {
        head=head.next;
        return;
    }
    else{
        Node curr=head;
        Node prev=null;
        for(int i=1;i<position;i++)
        {
            if(curr==null)
            {
                System.out.println("position is out of bounds");
                return;
            }
            prev=curr;
            curr=curr.next;   
        }
        prev.next=curr.next;     
    }

}
public void search(int key)
{
    if(head==null)
    {
        System.out.println("linklist is empty");
        return;
    }
    else{
        Node temp=head;
        int position=1;
        while(temp!=null)
        {
            if(temp.data==key)
            {
                System.out.println("Element found at position: " + position);
                return;
            }
            temp=temp.next;
            position++;
        }
        System.out.println("Element not found");
    }
}
public void display()
{
    if(head==null)
    {
        System.out.println("linklist is empty");
        return;
    }
    else{
        Node temp=head;
        while(temp!=null)
        {
            System.out.print(temp.data + " ");
            temp=temp.next;
        }
        System.out.println();
    }

}
public static void main(String[] args) {
    linkList list=new linkList();
    list.insertAtEnd(1);
    list.insertAtEnd(2);
    list.insertAtEnd(3);
    list.insertAtStart(0);
    list.insertAtPosition(4, 5);
    list.display();
    list.deleteAtPosition(3);
    list.display();
    list.search(2);
}
}
