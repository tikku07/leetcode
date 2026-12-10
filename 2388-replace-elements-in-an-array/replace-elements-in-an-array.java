class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> hp=new HashMap<>();
        int [] arr=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            hp.put(nums[i],i);
            arr[i] = nums[i];
        }
        int in=0;
        for(int j=0;j<operations.length;j++){
            if(hp.containsKey(operations[j][0])){
            in=hp.get(operations[j][0]);
                arr[in]=operations[j][1];
            }
           hp.remove(operations[j][0]);
           hp.put(operations[j][1],in);
        }
        return arr;
    }
}