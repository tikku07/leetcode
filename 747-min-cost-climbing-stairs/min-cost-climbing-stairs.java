class Solution {
    public int minCostClimbingStairs(int[] cost) {
         int prev=0;
        int prev2=0;
        for (int i=2;i<=cost.length;i++){
            int fs=prev +cost[i-1];
            int ss=Integer.MAX_VALUE;
            if (i>1){
                ss=prev2+cost[i-2];
            }
           int curr=Math.min(fs,ss);
            prev2=prev;
            prev=curr;
        }
return prev;
    }
}