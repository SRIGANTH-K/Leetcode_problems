class Solution {
    public int lcs(String s1,String s2,int n,int m, int[][] dp){
        if(n==0 || m==0) return 0;
        if (dp[n][m] != -1) return dp[n][m];
        if(s1.charAt(n-1) == s2.charAt(m-1)){
            dp[n][m] = 1+lcs(s1,s2,n-1,m-1,dp);
            return dp[n][m];
        }
        int op1=lcs(s1,s2,n-1,m,dp);
        int op2=lcs(s1,s2,n,m-1,dp);
        dp[n][m] = Math.max(op1,op2);
        return dp[n][m];
    }
    public int longestPalindromeSubseq(String s) {
        int n = s.length();
        int m = s.length();
        String s2 = "";
        for (int i=s.length()-1; i>=0; i--){
            s2+=s.charAt(i);
        }
        int[][] dp = new int[n+1][m+1];
        for(int i=0; i<=n; i++){
            Arrays.fill(dp[i],-1);
        }
        return lcs(s,s2,n,m,dp);
    }
}