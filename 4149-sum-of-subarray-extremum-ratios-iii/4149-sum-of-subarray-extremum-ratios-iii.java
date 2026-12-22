class Solution {
    public long extremumRatioSum(int[] nums) {
        long sum = 0;
        long x = 0;
        for(int i =0;i<nums.length;i++){
            if(i > 0 && nums[i] == nums[i-1]){
                x++;
            }else{
                x = 1;
            }
            sum += x;
        }
        return sum;
    }
}