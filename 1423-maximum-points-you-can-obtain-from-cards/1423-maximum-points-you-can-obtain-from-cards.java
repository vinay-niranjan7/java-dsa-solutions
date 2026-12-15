class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int currSum=0;
        int maxSum=0;
        for(int i=0; i<k; i++){
            currSum+=cardPoints[i];
        }

        maxSum=currSum;
        int r=cardPoints.length-1;
        for(int i=k-1; i>=0; i--){
            currSum-=cardPoints[i];
            currSum+=cardPoints[r];
            r--;
            maxSum=Math.max(currSum,maxSum);
        }

        return maxSum;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna