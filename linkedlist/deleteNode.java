import java.util.*;
class ListNode{
    int val;
    ListNode next=null;
    ListNode(int val){
        this.val=val;
        this.next=null;
    }
}
public class deleteNode {
       public ListNode deleteLinkedlist(ListNode head){
           if(head==null || head.next==null) return null;
           ListNode slow=head;
           ListNode fast=head;
           ListNode prev=null;
           while(fast!=null && fast.next!=null){
            prev=slow;
            slow=slow.next;
            fast=fast.next.next;
           }
           if(prev!=null){
            prev.next=slow.next;
           }
           return head;

       }
       public static void main(String args[]){
         Scanner sc= new Scanner(System.in);
        System.out.println("Enter no of nodes");
        int n=sc.nextInt();

        ListNode head=null,tail=null;
        for(int i=0;i<n;i++){
            int val=sc.nextInt();
            ListNode newNode=new ListNode(val);
            if(head==null){
                head=newNode;
                tail=newNode;
            }else{
                tail.next=newNode;
                tail=newNode;
            }
        }
        deleteNode sol=new deleteNode();
        ListNode deletedMiddle=sol.deleteLinkedlist(head);
        System.out.println("Deleted node");
        ListNode current=deletedMiddle;
        while(current!=null) {
            System.out.println(current.val+" ");
            current=current.next;
        }
        sc.close();
       }
    
}
