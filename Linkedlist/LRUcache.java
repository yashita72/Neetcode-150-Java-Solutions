import java.util.HashMap;
class LRUCache {
    HashMap<Integer,Node> map=new HashMap<>();
    class Node{
        int key,val;
        Node prev=null;
        Node next=null;
        Node(int key,int val){
            this.key=key;
            this.val=val;
        }}
    Node head=new Node(0,0);
    Node tail=new Node(0,0);
    int capacity=0;
    public LRUCache(int capacity) {
        this.capacity=capacity;
        head.next=tail;
        tail.prev=head;
    }
    void remove(Node node){
        Node temp1=node.prev;
        Node temp2=node.next;
        temp1.next=temp2;
        temp2.prev=temp1;
        
    }
    void insert(Node node){
        Node temp=head.next;
        node.next=temp;
        node.prev=head;
        head.next=node;
        temp.prev=node;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)){return -1;}
        Node node=map.get(key);
        remove(node);
        insert(node);
        return node.val;
        
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
          Node node=map.get(key);
          remove(node);
          map.remove(key);
        }
        if(map.size()==capacity){
            map.remove(tail.prev.key);
            remove(tail.prev);
        }
        Node node=new Node(key,value);
        insert(node);
        map.put(key,node);

        
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
//time complexiyt is constant 
//space complexity is O(capacity)