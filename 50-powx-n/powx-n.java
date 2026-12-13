class Solution {
    public double myPow(double x, int n) {
        long a=n;
        double ans=1;
        if(a<0)a=-a;
        while(a>0){
            if(a%2==0){
                x=x*x;
               a=a/2;
            }
            else{
                ans=ans*x;
                a=a-1;

            }
        }
    if(n<0) ans=(1/ans);
    return ans;
    }
}