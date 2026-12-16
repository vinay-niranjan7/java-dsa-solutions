class Solution {
    public int lengthOfLongestSubstring(String s) {

        int hash[] = new int[256];
        for(int i=0; i<256; i++){
            hash[i]=-1;
        }

        int r=0,l=0;
        int max=0,len=0;
        while(r < s.length()){
            if(hash[s.charAt(r)] != -1){
                if(hash[s.charAt(r)] >= l){
                    l=hash[s.charAt(r)]+1;
                }
            }
            len=r-l+1;
            max=Math.max(max,len);
            hash[s.charAt(r)]=r;
            r++;
        }
        return max;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna