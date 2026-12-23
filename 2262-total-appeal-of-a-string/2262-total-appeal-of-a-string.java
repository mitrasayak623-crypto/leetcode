
class Solution {
    public long appealSum(String s) {

        int[] last = new int[26];

        for (int i = 0; i < 26; i++) {
            last[i] = -1;
        }

        long sum = 0;
        long total = 0;

        for (int i = 0; i < s.length(); i++) {

            int index = s.charAt(i) - 'a';

            sum = sum + i - last[index];

            total = total + sum;

            last[index] = i;
        }

        return total;
    }
}
