import java.util.*;
public class reverseLl{
 static class ListNode{
    int val;
    ListNode next;
    ListNode(int val){
        this.val=val;
        this.next=null;
    }
}


    public ListNode reverseLinkedList(ListNode head){
    if(head==null || head.next==null) return head;
    ListNode prev=null;
    ListNode current=head;

    while(current!=null){
        ListNode next=current.next;
        current.next=prev;
        prev=current;
        current=next;
    }
    return prev;
    }
 
 
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
           System.out.println("Enter number of elements in the linkedlist");
           int n=sc.nextInt();
           ListNode head=null,tail=null;
           for(int i=0;i<n;i++){
            int val=sc.nextInt();
            ListNode newNode=new ListNode(val);
                     if(head==null){
                        head=newNode;
                        tail=newNode;
                   } else{
                    tail.next=newNode;
                    tail=newNode;
                   }
                }

                   reverseLl solution=new reverseLl();
                   ListNode reverseHead=solution.reverseLinkedList(head);
                   System.out.println("reverse the linked list");
                   ListNode current=reverseHead;
                   while(current!=null){
                    System.out.println(current.val+" ");
                    current=current.next;
                   }
                   sc.close();
           }
        }



    
 