class Solution {
    public boolean hasDuplicate(int[] nums) {
        int n=nums.length;
        HashMap<Integer,Integer>mp=new HashMap<>();
        for(int i=0;i<n;i++){
            if(mp.containsKey(nums[i])){
                return true;
            }
            mp.put(nums[i],mp.getOrDefault(nums[i],0)+1);
        }
        return false;
    }
}