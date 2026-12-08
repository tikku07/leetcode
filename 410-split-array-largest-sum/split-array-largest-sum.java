class Solution {
    public int splitArray(int[] nums, int k) {
        int low=max(nums),high=sum(nums);
        int ans=high;
        while(low<=high){
            int mid=low+(high-low)/2;
            
           int curr=func(nums,mid);
            if(curr<=k){
                ans=mid;
                 high=mid-1;
            }
            
            else low=mid+1;
           
        }
         return ans;
    }
    public int func(int []nums,int ind){
        int s=0;
        int ways=1;
        for(int i=0;i<nums.length;i++){
            if ((s+nums[i])<=ind){
                s+=nums[i];
            }
            else{
                ways++;
                s=nums[i];
            }
        }
        return ways;
    }
    public int max(int [] nums){
        int max=nums[0];
        for (int i=1;i<nums.length;i++){
            if(nums[i]>max)
            {
                max=Math.max(max,nums[i]);
            }
        }
        return max;
    }
    public int sum(int [] nums){
        int sums=0;
        for(int i=0;i<nums.length;i++){
            sums+=nums[i];
        }
        return sums;
    }
}