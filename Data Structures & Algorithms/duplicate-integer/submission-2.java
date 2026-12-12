class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer, Integer> numsHash = new HashMap<>();
        for (int i=0; i<nums.length; i++){
            int key = nums[i];
            int value = i;
            if(!numsHash.containsKey(key)){
                numsHash.put(key,value);
            } else {
                return true;
            }
        }
        return false;
    }
}