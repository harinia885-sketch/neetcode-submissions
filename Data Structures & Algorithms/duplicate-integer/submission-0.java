class Solution {
    public boolean hasDuplicate(int[] nums) {
        ArrayList<Integer> as=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(as.contains(nums[i])){
                return true;
            }
            as.add(nums[i]);
        }
        return false;
    }
    
}