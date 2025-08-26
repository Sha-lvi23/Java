

public class implementation {
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }
    }
    public static class linkedlist{
        Node head=null;
        Node tail=null;
        int size=0;
        void insertAtEnd(int val){
            Node temp=new Node(val);
            if(head==null){
                head=temp;
                

            }else{
            tail.next=temp;
            
         }
         tail=temp;
    }

    void deleteAt(int idx){
        if(idx==0) {
            head=head.next;
            size--;
            return;
        }
        Node temp=head;
        for(int i=1;i<=idx-1;i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;
        tail=temp;
        size--;
    }

    void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }
    int size(){
        Node temp=head;
        int count=0;
        while(temp!=null){
            count++;
            temp=temp.next;
        }
         return count;

    }

    void insertAtHead(int val){
        Node temp=new Node(val);
        if(head==null){//empty list
            head=tail=temp;

        }else{//non empty
            temp.next=head;
            head=temp;
        }
    }
        void insertAt(int idx,int val){
            Node t=new Node(val);
            Node temp=head;
            if(idx==size()){
                insertAtEnd(val);
                return;
            }
            else if(idx==0){
                insertAtHead(val);
                return;
            }
            else if(idx<0 || idx>size()){
                System.out.println("wrong index");
                return;
            }

            for(int i=1;i<=idx-1;i++){
                temp=temp.next;
            }
            t.next=temp.next;
            temp.next=t;
        }
        int getAt(int idx){
            if(idx<0 || idx>size()){
                System.out.println("wrong index");
                return -1;
            }

            Node temp=head;
            for(int i=1;i<=idx;i++){
                temp=temp.next;
            }
            return temp.data;
        }

    }
    public static void main(String[] args){
        linkedlist ll=new linkedlist();
        ll.insertAtHead(10);
        ll.insertAtEnd(4);
        ll.insertAtEnd(5);
        //ll.display();
       // System.out.println();
       // System.out.println(ll.size());
        ll.insertAt(2,10);
        //ll.display();
        System.out.println(ll.getAt(3));

    }

    
}
