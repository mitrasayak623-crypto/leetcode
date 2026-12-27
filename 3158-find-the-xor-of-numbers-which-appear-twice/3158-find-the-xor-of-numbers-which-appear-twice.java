class Solution {
    public int duplicateNumbersXOR(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int ans = 0;

        for(int num : nums){
            if(set.contains(num)){
                ans ^= num;
            }
            set.add(num);
        }
        return ans;
    }
}