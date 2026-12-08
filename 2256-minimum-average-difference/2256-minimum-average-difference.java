
class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum1 = 0;
        long sum2 = 0;
        long min = Long.MAX_VALUE;
        int ans = 0;

        for(int i = 0;i<nums.length;i++){
            sum2 += nums[i]; 
        }

        for(int i = 0;i < nums.length;i++){
            sum1 += nums[i];
            sum2 -= nums[i];

            long a = sum1/(i+1);
            long b = 0;

            if(i != nums.length-1){
                b = sum2/(nums.length-i-1);
            }

            if(Math.abs(a-b) < min){
                min = Math.abs(a-b);
                ans = i;
            }
        }
        return ans;
    }
}
