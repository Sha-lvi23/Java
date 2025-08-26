import java.util.*;
public class Palindrome {
static class ListNode {
    int val;
    ListNode next;
    ListNode(int val){
        this.val=val;
        next=null;
    }
}


    public boolean isPalindrome(ListNode head){
       ListNode slow=head;
       ListNode fast=head;
       while(fast!=null && fast.next!=null){
        slow=slow.next;
        fast=fast.next.next;
       }
       ListNode prev=null;
       ListNode temp=slow;
     while(temp!=null){
        ListNode front=temp.next;
        temp.next=prev;
        prev=temp;
        temp=front;
     }
     ListNode first=head;
     ListNode second=prev;
     while(second!=null){
        if(first.val!=second.val) return false;
        first=first.next;
        second=second.next;
     }
     return true;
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
    Palindrome solution=new Palindrome();
    boolean palindrome=solution.isPalindrome(head);
    
    if(palindrome){
        System.out.println("List is palindrome");
    }
    else{
        System.out.println("List is not palindrome");
    }
    sc.close();
}
}