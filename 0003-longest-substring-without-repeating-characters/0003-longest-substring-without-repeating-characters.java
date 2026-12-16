class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max=0;
        int len=0;
        
        for(int i=0; i<s.length(); i++){
            boolean seen[] = new boolean[256];
            for(int j=i; j<s.length(); j++){
                if(seen[s.charAt(j)]) break;
                seen[s.charAt(j)]=true;
                len=j-i+1;
                max=Math.max(max,len);
            }
        }
        return max;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna