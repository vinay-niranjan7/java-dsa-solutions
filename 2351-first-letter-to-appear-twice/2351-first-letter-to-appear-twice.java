class Solution {
    public char repeatedCharacter(String s) {
        boolean arr[] = new boolean[26];
        for(char ch : s.toCharArray()){
            if(arr[ch-'a']==true) return ch;
            arr[ch-'a']=true;
        }
        return ' ';
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna