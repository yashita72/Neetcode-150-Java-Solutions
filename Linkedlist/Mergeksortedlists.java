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
import java.util.*;
class Mergeksortedlists {
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists.length==0||lists==null){
            return null;
        }
        PriorityQueue<ListNode> pq=new PriorityQueue<>((a,b)->Integer.compare(a.val,b.val));
        ListNode dummy=new ListNode(0);
        ListNode tail=dummy;
        for (ListNode list :lists){
            if(list!=null){pq.add(list);}
        }
        while(!pq.isEmpty()){
                ListNode smallest=pq.poll();
                tail.next=smallest;
                tail=tail.next;
                if(smallest.next!=null){
                    pq.add(smallest.next);
                }
         }
         return dummy.next;

            
        }
    }
//time complexity is O(Nlogk)k is the total number of lists in the array and N is the total no of elements
//space complexiyt isO(k)