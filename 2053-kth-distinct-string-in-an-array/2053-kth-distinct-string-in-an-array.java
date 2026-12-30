class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> map = new HashMap<>();

        String ans = "";
        for(String str : arr){
            if(!map.containsKey(str)){
                map.put(str, 1);
            }
            else{
                map.put(str, map.get(str) + 1);
            }
        }

        for(String str : arr){
            if(map.get(str) == 1){
                ans = str;
                k--;
            }
            if(k == 0) {
                return ans;
            }
        }
        return "";
    }
}