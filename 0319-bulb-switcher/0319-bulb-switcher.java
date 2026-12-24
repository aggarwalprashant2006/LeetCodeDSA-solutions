class Solution {
    public int bulbSwitch(int n) {
        int count = 1;
        int i = 3;
        int b = i+2;
        while(i < n){
            i += b;
            b += 2;
            count++;
        }
        if(n == 0){
            return 0;
        }
        return count;
    }
}