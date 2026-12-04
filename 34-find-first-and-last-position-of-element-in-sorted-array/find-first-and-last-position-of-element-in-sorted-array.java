class Solution {
    public int[] searchRange(int[] nums, int target) {
       int low=0,high=nums.length-1;int lb= -1;
        while(low<=high){
        int mid=low+(high-low)/2;

        if(nums[mid]==target) {
 lb=mid;
  high=mid-1;
        }
          
        else if(nums[mid]>target)  high=mid-1;
        
        else low=mid+1;
    

       }
       if(lb==-1) return new int[]{-1,-1};
       low=0;high=nums.length-1;int up= -1;
       while(low<=high){
        int mid=low+(high-low)/2;
        if(nums[mid]==target) {
            up=mid;
             low = mid + 1; }
        else if(nums[mid]<target) low=mid+1;  
        
        else  high=mid-1;
    

       }


     return new int[] {lb,up};
    }
}