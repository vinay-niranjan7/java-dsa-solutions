class Solution {
    public int numberOfSubstrings(String s) {
        int ans=0;
        int n = s.length();
        for(int i=0; i<n; i++){
            int hash[] = new int[3];
            for(int j=i; j<n; j++){
                hash[s.charAt(j)-'a'] = 1;
                if(hash[0]+hash[1]+hash[2] == 3){
                    ans=ans+(n-j);
                    break;
                }
            }
        }
        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna