public class BST {
    NodeBst root;
    public BST()
    {
        this.root=null;
    }
   //lets create the method of insertion
   NodeBst Insertion(NodeBst root,int data)
   {
    if(root==null)
    {
        return new NodeBst(data);
    }
    if (data<root.data) 
    {
        root.left = Insertion(root.left,data);

    }else{
        root.right=Insertion(root.right,data);
    }
    return root;
   }
  public void Insertion(int data)
  {
    root=Insertion(root,data);
  }  

  //searching
  NodeBst Searching(NodeBst root,int value)
  {
    if(root==null|| root.data==value)
    {
        return root;
    }else if(value>root.data)
    {
        return Searching(root.right,value);
    }else{
        return Searching(root.left,value);
    }
  }
  public void Searching(int value)
  {
    NodeBst searchvalue=Searching(root, value);
    if(searchvalue==null)
    {
        System.out.println("not found");

    }else{
        System.out.println("found");
    }
  }
  NodeBst insert(NodeBst root,int num)
  {
    if(root==null)
    {
        return new NodeBst(num);
    }else if(num>root.data)
    {
        root.right=insert(root.right, num);
    }else {
        root.left=insert(root.left, num);
    }
    return root;
  }
  public void insert(int num)
  {
    root=insert(root, num);
  }
NodeBst Deletion(NodeBst root,int value)
{
     
    if(root==null)
    {
        return null;
    }
    if(value>root.data)
    {
        root.right=Deletion(root.right, value);
    }
    else if(value<root.data)
    {
        root.left=Deletion(root.left,value);
    }
    else
    {
        if(root.left==null && root.right==null)
        {
           return root=null;
        }else if(root.right!=null && root.left!=null)
        {
           
            NodeBst temp=findMin(root.right);
            root.data=temp.data;
            root.right= Deletion(root.right, temp.data);
        }
        else{
            if(root.left!=null)
            {
                return root.left;
            }else
            {
                return root.right;
            }
        }
    }
    return root;

}
NodeBst findMin(NodeBst root)
            {
                while(root.left!=null)
                {
                    root=root.left;
                }
                
             return root;   
            }
    
}
