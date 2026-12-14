class Solution {
    public int shipWithinDays(int[] weights, int days) {

        int low = 0;
        int high = 0;

        for (int i = 0; i < weights.length; i++) {
            low = Math.max(low,weights[i]);
            high += weights[i];
        }

        while (low < high) {

            int mid = low + (high - low)/2;
            int day = 1;
            int capacity = 0;

            for (int i = 0; i < weights.length; i++) {

                if (capacity + weights[i]>mid) {
                    day++;
                    capacity = 0;
                }

               capacity += weights[i];
            }

            if (day <= days) {
                high = mid;
            } else {
               low = mid + 1;
            }
        }

        return low;
    }
}