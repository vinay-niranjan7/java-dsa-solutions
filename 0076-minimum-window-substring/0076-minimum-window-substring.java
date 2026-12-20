class Solution {
    public String minWindow(String s, String t) {
        int minLen = Integer.MAX_VALUE;
        int startIdx=-1;
        for(int i=0; i<s.length(); i++){
            int hash[] = new int[256];
            for(int k=0; k<t.length(); k++){
                hash[t.charAt(k)]++;
            }
            int cnt=0;
            for(int j=i; j<s.length(); j++){
                if(hash[s.charAt(j)] > 0){
                    cnt++;
                }
                hash[s.charAt(j)]--;
                if(cnt == t.length()){
                    if(j-i+1 < minLen){
                        minLen=j-i+1; 
                        startIdx=i;
                    }
                    break;
                }
            }
        }
        if (startIdx == -1) return "";
        return s.substring(startIdx, startIdx + minLen);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna