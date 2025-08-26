

public class dlList {
    Node head;


    class Node{
        int data;
        Node next,prev;

        Node(int x){
            data=x;
            next=null;
            prev=null;
        }
    }
    //insert at first position
    public void insertNode(int data){
        Node newNode=new Node(data);

        newNode.next=head;
        newNode.prev=null;

        if(head!=null){
            head.prev=newNode;
        }
         //changing head
        head=newNode;
        System.out.println(newNode.data + "inserted");

    }
    public void display(){
        Node temp=head;
        Node end=null;

        System.out.print("\nIn forward: ");
        while(temp!=null){
            System.out.print(temp.data+ " ");
            end=temp;
            temp=temp.next;


        }
        System.out.print("\nIn backward: ");
        while(end!=null){
            System.out.print(end.data+ " ");
            end=end.prev;
        }
        System.out.println("\n");
    }

    public void deleteNode(){
        Node temp=head;
        if(head==null){
            System.out.print("Linked list is empty");
            return;

        }
        if(temp.next==null){
            System.out.print(temp.data + " deleted");
            head=null;
            return;
        }

        head=head.next;
        head.prev=null;
    }
    
}

class main{
    public static void main(String args[]){
        dlList  dll = new dlList();
       dll.insertNode(26);
       dll.insertNode(22);
       dll.insertNode(21);
       dll.insertNode(20);

       dll.display();

       dll.deleteNode();
       dll.deleteNode();
       dll.deleteNode();
       
    }
}
