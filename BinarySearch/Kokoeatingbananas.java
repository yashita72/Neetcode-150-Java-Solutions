package BinarySearch;
class Kokoeatingbananas {
    public int minEatingSpeed(int[] piles, int h) {
        int left=1;
        int right=0;
        for(int pile:piles){//O(n)
            if(pile>right){right=pile;}
        }
        int mid;
        long total_hours;
        int ans=0;
        while(left<=right){//O(log(m))
            mid=(right-left)/2+left;
            total_hours=0;
            for(int i=0;i<piles.length;i++){//O(n)
                total_hours+=(piles[i]+mid-1)/mid;
            }
            if(total_hours<=h){
                ans=mid;
                right=mid-1;
            }
            else{
                left=mid+1;
            }
            
        }
        return ans;
    }
}//total time complexity is O(nlogm)
//space complexity is constant
