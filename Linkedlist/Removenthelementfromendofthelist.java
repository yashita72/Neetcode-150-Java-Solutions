/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class removeNthFromEnd {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int count=0;
        ListNode temp=head;
        while(temp!=null){//O(n)
            count++;
            temp=temp.next;
        }
        if (count==n){
            return head.next;
        }
        ListNode current=head;
        for(int i =0;i<count-n-1;i++){//O(n)
           current=current.next;
        }
        current.next=current.next.next;
        return head;
        //space complexity is constant



        
    }
}