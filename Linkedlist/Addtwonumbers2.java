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
import java.util.Stack;
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        Stack<Integer> s1=new Stack<>();
        Stack<Integer> s2=new Stack<>();
        ListNode dummy=new ListNode(0);
        ListNode current=dummy;
        while(l1!=null){
            s1.push(l1.val);
            l1=l1.next;
        }
        while(l2!=null){
            s2.push(l2.val);
            l2=l2.next;
        }
        int carry=0;
        int sum=0;
        while(!s1.isEmpty()||!s2.isEmpty()||carry!=0){
            sum=carry;
            if(!s1.isEmpty()){
                sum+=s1.pop();
            }
            if(!s2.isEmpty()){
                sum+=s2.pop();
            }
            int digit=sum%10;
            current.next=new ListNode(digit);
            carry=sum/10;
            current=current.next;
        }
        ListNode prev=null;
        current=dummy.next;
        while(current!=null){
            ListNode nexttemp=current.next;
            current.next=prev;
            prev=current;
            current=nexttemp;
        }
        return prev;

    }//time complexity is O(n+m) and space is O(n+m)
}