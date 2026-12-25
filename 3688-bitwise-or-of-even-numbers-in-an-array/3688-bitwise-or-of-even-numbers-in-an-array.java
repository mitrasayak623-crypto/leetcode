class Solution {
    public int evenNumberBitwiseORs(int[] nums) {
        int or = 0;
        for(int i = 0; i < nums.length; i++){
            or = (nums[i] % 2 == 0) ? or | nums[i] : or;
        }
        return or;
    }
}