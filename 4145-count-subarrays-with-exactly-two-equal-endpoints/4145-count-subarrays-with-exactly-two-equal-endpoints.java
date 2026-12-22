class Solution {
    public int countSubarrays(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i =0;i<nums.length;i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        int i =0;
        int sum = 0;
        while(i < nums.length && !map.isEmpty()){
            if(map.containsKey(nums[i])){
                int a = map.remove(nums[i]);
                sum += a-1;
            }
            i++;
        }
        return sum;
    }
}