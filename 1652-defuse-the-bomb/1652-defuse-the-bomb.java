class Solution {
    public int[] decrypt(int[] code, int k) {
        int[] ans = new int[code.length];
        if(k==0) return ans;
        int sum = 0;
        int first = 1,
        last = k;
        if(k<0){
            first = code.length-(-1*k);
            last = code.length-1;
        }
        for(int i = first;i<=last;i++)
            sum+=code[i];

        for(int i = 0;i< ans.length;i++){
            ans[i] = sum;
            sum = sum -code[first%code.length];
            sum = sum + code[(last+1)% code.length];
            first++;
            last++;
        }
        return ans;
    }
}