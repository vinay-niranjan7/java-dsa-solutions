class Solution {
    public String removeKdigits(String num, int k) {
        if (num.length() == k) return "0";
        ArrayDeque<Character> stk = new ArrayDeque<>();

        for(int i=0; i<num.length(); i++){
            while(!stk.isEmpty() && k>0 && (stk.peek()-'0') > (num.charAt(i)-'0')){
                stk.pop();
                k--;
            }
            stk.push(num.charAt(i));
        }

        while (k>0 && !stk.isEmpty()) {
            stk.pop();
            k--;
        }

        if(stk.isEmpty()) return "0";

        StringBuilder ans = new StringBuilder();
        while(!stk.isEmpty()){
            ans.append(stk.peek());
            stk.pop();
        } 

        while (ans.length() != 0 && ans.charAt(ans.length()-1) == '0') {
            ans.deleteCharAt(ans.length() - 1);
        }

        ans.reverse();
        if (ans.length() == 0) return "0";
        return ans.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna