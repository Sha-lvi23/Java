import java.util.*;
class ListNode{
    int val;
ListNode next;
ListNode(int val){
    this.val=val;
    this.next=null;
}
}
public class middle {
    public ListNode middleNode(ListNode head){
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of elements in the list");
        int n=sc.nextInt();
        if(n<=0){
            System.out.println("List is empty");
            sc.close();
            return;
        }
        System.out.println("Enter the elements of the list");
        ListNode head=new ListNode(sc.nextInt());
        ListNode current=head;
        for(int i=1;i<n;i++){
            current.next=new ListNode(sc.nextInt());
            current=current.next;
        }
        sc.close();
        middle solution=new middle();
        ListNode middle=solution.middleNode(head);
        System.out.println("Middle element is: "+middle.val);

    }

    
    
}

