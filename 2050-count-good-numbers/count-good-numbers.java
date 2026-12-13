class Solution {
    public static final long MOD=1_000_000_007;
    public int countGoodNumbers(long n) {
        long evenpos=(n+1)/2;
    long oddpos=n/2;
        long eve=myPow(5,evenpos);
        long odd=myPow(4,oddpos);
        return (int)((eve*odd)%MOD);
    }
     public long myPow(long x, long n) {
        long a=n;
        long ans=1;
        if(a<0)a=-a;
        while(a>0){
            if(a%2==0){
                x=(x*x)% MOD;
               a=a/2;
            }
            else{
                ans=(ans*x)% MOD;
                a=a-1;

            }
        }
    if(n<0) ans=(1/ans);
    return (long)ans;
    }
}