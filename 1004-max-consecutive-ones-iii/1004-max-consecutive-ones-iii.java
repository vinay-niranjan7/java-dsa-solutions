class Solution {
    public int longestOnes(int[] nums, int k) {
        if(nums.length==1 && nums[0]==0) return 1;
        int cnt=0;
        for(int i=0; i<nums.length; i++){
            if(nums[i]==1) cnt++;
        }
        if(cnt==0) return k;
        int max=0,len=0;
        for(int i=0; i<nums.length; i++){
            int zeros=0;
            for(int j=i; j<nums.length; j++){

                if(nums[j] == 0) zeros++;
                if(zeros <= k){
                    len=j-i+1;
                    max=Math.max(max,len);
                }
                else break;
            }
        }  
        return max;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna