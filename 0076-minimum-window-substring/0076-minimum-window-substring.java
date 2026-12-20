class Solution {
    public String minWindow(String s, String t) {
        int minLen = Integer.MAX_VALUE;
        int startIdx=-1;
        int l=0,r=0,cnt=0;
        int hash[] = new int[256];
        for(int k=0; k<t.length(); k++){
            hash[t.charAt(k)]++;
        }
        while( r <s.length() ){
        
            if(hash[s.charAt(r)] > 0){
                cnt++;
            }
            hash[s.charAt(r)]--;
            while(cnt == t.length()){
                if(r-l+1 < minLen){
                    minLen=r-l+1; 
                    startIdx=l;
                }
                hash[s.charAt(l)]++;
                if(hash[s.charAt(l)] > 0){
                    cnt--;
                }
                l++;
            }
            r++;
        }
        if (startIdx == -1) return "";
        return s.substring(startIdx, startIdx + minLen);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna