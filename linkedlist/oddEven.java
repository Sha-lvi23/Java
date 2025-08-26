import java.util.Scanner;
public class oddEven {
static class ListNode{
    int val;
    ListNode next;
    ListNode(int val){
        this.val=val;
        this.next=null;
    }
}


    public ListNode oddEvenList(ListNode head){
             if(head==null || head.next==null) return null;
             ListNode odd=head;
             ListNode even=head.next;
             ListNode evenHead=even;

             while(even!=null && even.next!=null){
                 odd.next=odd.next.next;
                 odd=odd.next;
                 even.next=even.next.next;
                 even=even.next;
             }
             odd.next=evenHead;
             return head;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        
        if(n<=0){
            System.out.println("List is empty");
            sc.close();
            return;
        }
        ListNode head=new ListNode(sc.nextInt());
        ListNode tail=head;
        for(int i=1;i<n;i++){
            tail.next=new ListNode(sc.nextInt());
            tail=tail.next;
        }


            oddEven sol=new oddEven();
            ListNode ans=sol.oddEvenList(head);
            ListNode current=ans;
            while(current!=null){
                System.out.println(current.val+" ");
                current=current.next;
            }
            sc.close();
        }
    }
    

