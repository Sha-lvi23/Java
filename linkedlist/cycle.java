
import java.util.*;
public class cycle {
static class ListNode{
    int val;
    ListNode next;
    ListNode(int val){
        this.val=val;
        next=null;
    }
}

    public static boolean hasCycle(ListNode head){
        ListNode fast=head;
        ListNode slow=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                return true;
            }
        }
        return false;
    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        if(n<=0){
            System.out.println("List is empty");
            sc.close();
            return;
        }
        System.out.println("Enter node values");
        ListNode head=new ListNode(sc.nextInt());
        ListNode current=head;
        for(int i=1;i<n;i++){
            current.next=new ListNode(sc.nextInt());
            current=current.next;
        }

       if(hasCycle(head)){
                     System.out.println("Cycle is present");
                }
                else{
                     System.out.println("Cycle is not present");
              }
       
           sc.close();
           
           
       }
    }