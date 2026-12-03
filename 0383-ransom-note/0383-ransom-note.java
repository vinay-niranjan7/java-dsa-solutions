class Solution {
    public boolean canConstruct(String s1, String s2) {
        
        int arr1[] = new int[26];
        int arr2[] = new int[26];

        for(char ch: s1.toCharArray()){
            arr1[ch-'a']++;
        }

        for(char ch: s2.toCharArray()){
            arr2[ch-'a']++;
        }

        for(int i=0; i<arr1.length; i++){
            if(arr1[i]>arr2[i]) return false;
        }
        return true;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna