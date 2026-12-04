/**
  Definition for singly-linked list.
 public class ListNode {
      int val;
      ListNode next;
     ListNode() {}
     ListNode(int val) { this.val = val; }
     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Addtwonumbers{
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy=new ListNode(0);
        ListNode current=dummy;
        int carry=0;
        int sum=0;
        while(l1!=null || l2!=null ||carry!=0){
            if(l1==null&&l2!=null){
                sum=l2.val+carry;
                l2=l2.next;
                }
            else if(l1!=null && l2==null){ 
                sum=l1.val+carry;
                l1=l1.next;
            }
            else{
                if(l1==null && l2==null){
                    sum=carry;
                }
                else if (l1!=null && l2!=null){
                sum=l1.val+l2.val+carry;
                l1=l1.next;
                l2=l2.next;
                }}
            int digit=sum%10;
            current.next=new ListNode(digit);
            carry=sum/10;
            current=current.next;
            
        }
        return dummy.next;

        
    }
}//time complexity is O(max(n,m))
//space complexity is O(max(n,m)+1)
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
class Solution2 {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy=new ListNode(0);
        ListNode current=dummy;
        int carry=0;
        int sum=0;
        while(l1!=null || l2!=null ||carry!=0){
            sum=carry;
            if(l1!=null){
                sum+=l1.val;
                l1=l1.next;

            }
            if(l2!=null){
                sum+=l2.val;
                l2=l2.next;
            }
            int digit=sum%10;
            current.next=new ListNode(digit);
            carry=sum/10;
            current=current.next;
            
        }
        return dummy.next;

        
    }
}