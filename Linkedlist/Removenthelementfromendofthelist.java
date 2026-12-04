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
class Removenthelementfromendofthelist {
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
class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
       ListNode dummy= new ListNode(-1);
       dummy.next=head;
       ListNode left=dummy;
       ListNode right=head;
       for(int i =0;i<n;i++){
        right=right.next;
       }
       while(right!=null){
        right=right.next;
        left=left.next;
       }
       left.next=left.next.next;
       return dummy.next;

        
    }//time and space complexity is O(n ) and space wali is constant
}