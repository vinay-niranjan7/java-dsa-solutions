class Solution {
    public int numberOfSubstrings(String s) {
        int ans=0;
        int n = s.length();
        int lastSeen[] = new int[3];
        for(int i=0; i<=2; i++){
            lastSeen[i]=-1;
        }
        for(int i=0; i<n; i++){
            lastSeen[s.charAt(i)-'a']=i;
            if((lastSeen[0] != -1) && (lastSeen[1] != -1) && (lastSeen[2] !=-1)){
                ans += 1 + Math.min(lastSeen[0], Math.min(lastSeen[1], lastSeen[2]));
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna