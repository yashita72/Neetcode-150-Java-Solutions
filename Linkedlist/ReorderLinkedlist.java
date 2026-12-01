
 class ListNode {
     int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }

public class ReorderLinkedlist {
    public void reorderList(ListNode head) {
        ListNode fast=head; 
        ListNode slow=head;
        while(fast!=null && fast.next!=null){//timecomplexity is O(n/2)
            fast=fast.next.next;
            slow=slow.next;
        }
        ListNode prev=null; //time complexity is O(n/2)
        ListNode current=slow.next;
        slow.next=null;
        while(current!=null){
            ListNode nextTemp=current.next;
            current.next=prev;
            prev=current;
            current=nextTemp;
        }
        ListNode first=head;//time complexity is O(n/2)
        ListNode second=prev;
        while(second!=null){
            ListNode temp1=first.next;
            ListNode temp2=second.next;
            first.next=second;
            second.next=temp1;
            first=temp1;
            second=temp2;

        }
        //space complexity is constant
      
       
       
        
    }
}
    