class Solution {
    static int[] dp;
    public int fib(int n) {
       dp = new int[n+1];
        return nthFibonacci(n);
    }
    public int nthFibonacci(int n){
        if(n<=1) return n;
        if(dp[n]!=0) return dp[n];
        int ans = nthFibonacci(n-1) + nthFibonacci(n-2);
        dp[n]= ans;
        return ans;
    }
}