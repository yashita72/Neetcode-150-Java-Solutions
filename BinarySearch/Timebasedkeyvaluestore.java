import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
class TimeMap {
    class Pair{
        int timestamp;
        String value;
        Pair(int timestamp,String value){
            this.timestamp=timestamp;
            this.value=value;
        }
    }
    HashMap<String,List<Pair>> map =new HashMap<>();
    public TimeMap() {
        map=new HashMap<>();
        
    }
    public void set(String key, String value, int timestamp) {
        map.putIfAbsent(key,new ArrayList<>());
        map.get(key).add(new Pair(timestamp,value));
    }
    public String get(String key, int timestamp) {
        String ans = "";
       if (!map.containsKey(key)) return "";
       List<Pair> list = map.get(key);
       int left=0;
       int right=list.size()-1;
       while(left<=right){
        int mid=(right-left)/2+left;
        if (list.get(mid).timestamp<=timestamp)
        {
            ans = list.get(mid).value;
            left=mid+1;
        }
        else if (list.get(mid).timestamp>timestamp){
            right=mid-1;
        }

       }
       return ans;
    }
    public HashMap<String, List<Pair>> getMap() {
        return map;
    }
    public void setMap(HashMap<String, List<Pair>> map) {
        this.map = map;
    }
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */