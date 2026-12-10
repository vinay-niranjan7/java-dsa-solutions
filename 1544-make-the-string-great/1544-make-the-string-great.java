class Solution {
    public String makeGood(String s) {

        if(s.length() == 1)
            return s;
        
        StringBuilder str = new StringBuilder(s);

        for(int i = 0; i < str.length() - 1; i++){

            if(Math.abs(str.charAt(i) - str.charAt(i + 1)) == 32){
                str.deleteCharAt(i + 1);
                str.deleteCharAt(i);
                i = -1;
            }
        }
        return str.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna