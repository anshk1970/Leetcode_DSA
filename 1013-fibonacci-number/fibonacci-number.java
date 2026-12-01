class Solution {
    public int fib(int n) {
      int[] dp = new int[n+1];  //0 to n
      if(n>=1) dp[1] = 1;
      for(int i = 2;i<=n;i++)
          dp[i] = dp[i-1]+ dp[i-2];
        
      return dp[n];
        
    
    // static int[] dp;
    // public int fib(int n) {
    //    dp = new int[n+1];
    //     return nthFibonacci(n);
    // }
    // public int nthFibonacci(int n){
    //     if(n<=1) return n;
    //     if(dp[n]!=0) return dp[n];
    //     int ans = nthFibonacci(n-1) + nthFibonacci(n-2);
    //     dp[n]= ans;
    //     return ans;
    }
}