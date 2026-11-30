/** Definition for singly-linked list. */
class ListNode {
    int val;
    ListNode next;

    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

class reversealinkedlist
 {
    public ListNode reverseList(ListNode head) {
        if(head==null){return null;}
        ListNode current=head;
        ListNode prev=null;
        while(current!=null){
            ListNode nextTemp=current.next;
            current.next=prev;
            prev=current;
            current=nextTemp;
        }
        return prev;
    }
}
//time complexity is big oh of n and space complexity is constant