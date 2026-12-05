class Solution {
    public int climbStairs(int n) {
       int onestep=1;
       int twostep=2;
        int current =0;
        if (n <= 2) return n;
        for(int i=3;i<=n;i++){
            current=onestep+twostep;
           onestep= twostep;
            twostep=current;
        }
       return current;
    }
    
}