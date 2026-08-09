class Solution {
public:
    bool hasDuplicate(vector<int>& nums) {
        sort(nums.begin(),nums.end());
        int n=nums.size();
        int j=0;
        for(int i=1;i<n;i++){
            if(nums[i]==nums[j]){
                return true;
            }
            else{
                j++;
            }
        }
        return false;
    }
};