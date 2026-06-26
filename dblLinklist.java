public class dblLinklist {
    Node head;
    public dblLinklist()
    {
        this.head=null;   
    }
    public void insertAtStart(int data)
    {
        Node newNode=new Node(data);
        if(head==null)
        {
            newNode.next=null;
            newNode.prev=null;
            head=newNode;
            return;
        }
        else{
            newNode.next=head;
            head.prev=newNode;
            head=newNode;

        }

    }
    public void insertAtEnd(int data)
    {
        Node newNode=new Node(data);
        if(head==null)
        {
            newNode.next=null;
            newNode.prev=null;
            head=newNode;
            return;
        }
        if(head.next==null)
        {
            head.next=newNode;
            newNode.prev=head;
            return;
        }
        else{
            Node temp=head;
            while(temp.next!=null)
            {
                temp=temp.next;
            }
            temp.next=newNode;
            newNode.prev=temp;
        }
    }
    public void insertAtPosition(int data,int position)
    {
         Node newNode=new Node(data);
        if(head==null)
        {
            newNode.next=null;
            newNode.prev=null;
            head=newNode;
            return;
        }
        if(head.next==null)
        {
            head.next=newNode;
            newNode.prev=head;
            return;
        }
        else{
            Node temp=head;
            for(int i=1;i<position-1;i++)
            {
                if(temp==null)
                {
                    System.out.println("invalid position");
                    return;

                }
                temp=temp.next;
            }
            newNode.next=temp.next;
            temp.next.prev=newNode;
            newNode.prev=temp;
            temp.next=newNode;
            
        }
    }
}
