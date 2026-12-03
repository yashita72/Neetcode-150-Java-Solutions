import java.util.ArrayDeque;
import java.util.Deque;

public class Slidingwindowmaximum {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n=nums.length;
        int []res=new int[n-k+1];
        Deque<Integer> dq= new ArrayDeque<>();
        for(int i =0;i<n;i++){
            if(!dq.isEmpty()&&dq.peekFirst()<i-k+1){
                dq.pollFirst();
            }
            while(!dq.isEmpty()&&nums[dq.peekLast()] < nums[i]){
                dq.pollLast();
            }
            dq.offerLast(i);
            if(i>=k-1){
                res[i - k + 1] = nums[dq.peekFirst()];
            }
        }
        return res;


        
    }
} 
//time complexity is O(n)
//space complexity is O(k) due to deque