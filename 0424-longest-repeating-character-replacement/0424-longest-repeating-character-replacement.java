class Solution {
    public int characterReplacement(String s, int k) {
        int maxLen=0;
        HashSet <Character> set= new HashSet<>();
        for(char ch : s.toCharArray()){
            set.add(ch);
        }
        if(set.size()==1) return s.length();
        for(int i=0; i<s.length(); i++){
            int hash[] = new int[26];
            int maxFreq=0;
            for(int j=i; j<s.length(); j++){
                hash[s.charAt(j)-'A']++;
                maxFreq=Math.max(maxFreq,hash[s.charAt(j)-'A']);
                int changes=(j-i+1)-maxFreq;
                if(changes<=k){
                    maxLen=Math.max(maxLen,j-i+1);
                }
                else{
                    break;
                }
            }
        }
        return maxLen;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna