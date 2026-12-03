class Minimumwindowsubstring
 {
    public String minWindow(String s, String t) {
        if(s.length()<t.length()){
            return "";
        }
        int[]targetcount=new int[128];
        int[]windowcount=new int[128];
        int need=0;
        for(char c:t.toCharArray()){
            if (targetcount[c]==0){
                need++;
            }
            targetcount[c]++;
        }
        int have=0;
        int left=0;
        int min_length=Integer.MAX_VALUE;
        int startIndex=0;
        for(int right=0;right<s.length();right++){
            char c=s.charAt(right);
            windowcount[c]++;
            if(targetcount[c]>0&&windowcount[c]==targetcount[c]){
                have++;
            }
            while(have==need){
                if(right-left+1<min_length){
                    min_length=right-left+1;
                    startIndex=left;
                }
                char leftchar=s.charAt(left);
                windowcount[leftchar]--;
                if(targetcount[leftchar]>0&&windowcount[leftchar]<targetcount[leftchar]){
                    have--;
                }
                left++;
            }
        }
            return min_length == Integer.MAX_VALUE ? "" : s.substring(startIndex, startIndex + min_length);
    }
      //time complexity is O(length of s + length of t)  
      //space complexity is constant

          
 }
    
