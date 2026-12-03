class Solution {
    public int countCharacters(String[] words, String chars) {

        int ans = 0;
        int arr1[] = new int[26];

        for (char ch : chars.toCharArray()) {
            arr1[ch - 'a']++;
        }

        for (int i = 0; i < words.length; i++) {

            int arr2[] = new int[26];
            boolean canForm = true;

            for (char ch : words[i].toCharArray()) {
                arr2[ch - 'a']++;

                if (arr2[ch - 'a'] > arr1[ch - 'a']) {
                    canForm = false;
                    break;
                }
            }

            if (canForm) {
                ans += words[i].length();
            }
        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna