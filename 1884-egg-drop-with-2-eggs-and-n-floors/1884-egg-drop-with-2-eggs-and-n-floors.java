class Solution {
    public int twoEggDrop(int n) {
        double f = (-1+(Math.sqrt(1+(8*n))))/2;
        boolean isInteger = (f % 1 == 0);
        if(isInteger){
            return (int)f;
        }else{
            int num = (int)f;
            return num+1;
        }
    }
}