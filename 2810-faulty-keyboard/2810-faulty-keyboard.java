class Solution {
    private void reverseString(int start, int end, StringBuilder str) {
        while (start < end) {
            char temp = str.charAt(start);
            str.setCharAt(start, str.charAt(end));
            str.setCharAt(end, temp);

            start++;
            end--;
        }
    }

    public String finalString(String s) {
        StringBuilder str = new StringBuilder(s);

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == 'i') {
                str.deleteCharAt(i);
                reverseString(0, i - 1, str);
                i = -1;
            }
        }

        return str.toString();
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna