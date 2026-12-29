class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] state = new int[101];

        for(int bulb : bulbs){
            state[bulb] ^= 1;
        }

        List<Integer> ls = new ArrayList<>();
        for(int i = 1; i < 101; i++){
            if(state[i] == 1){
                ls.add(i);
            }
        }

        return ls;

    }
}