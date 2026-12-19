class Solution {
    public int numberOfSubstrings(String s) {
        int ans=0;
        for(int i=0; i<s.length(); i++){
            int hash[] = new int[3];
            for(int j=i; j<s.length(); j++){
                hash[s.charAt(j)-'a'] = 1;
                if(hash[0]+hash[1]+hash[2] == 3){
                    ans++;
                }
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna