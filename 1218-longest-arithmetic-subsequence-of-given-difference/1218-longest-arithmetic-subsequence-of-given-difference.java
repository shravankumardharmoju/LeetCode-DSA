class Solution {
    public int longestSubsequence(int[] arr, int diff) {
        int[] dp=new int[20002];
        int ans=0;
        for(int i:arr){
            int prev=i-diff;
            int k=prev+10000;
            if(k>=0 && k<20002)
                dp[i+10000]=dp[k]+1;
            else
                dp[i+10000]=1;
            ans=Math.max(ans,dp[i+10000]);
        }
        return ans;
            
    }
}