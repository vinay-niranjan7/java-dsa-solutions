class Solution {
    public boolean areOccurrencesEqual(String s) {

        int arr[] = new int[26];
        for (char ch : s.toCharArray()) {
            arr[ch - 'a']++;
        }

        int freq = arr[s.charAt(0) - 'a'];
        for (int i = 0; i < 26; i++) {
            if (arr[i] != 0 && arr[i] != freq) {
                return false;
            }
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna