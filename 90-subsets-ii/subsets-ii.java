class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans=new ArrayList<>();
 
    func(0,nums,new ArrayList<Integer>(),ans);
    return ans;
        
    }
    public void func(int ind,int[]arr,ArrayList<Integer>ds,List<List<Integer>>ans){
        ans.add(new ArrayList<>(ds));
        for(int i=ind;i<arr.length;i++){
            if(i!=ind && arr[i]==arr[i-1]) continue;
            ds.add(arr[i]);
            func(i+1,arr,ds,ans);
       
        ds.remove(ds.size()-1);
 }
    }
}