class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();

        int n = nums.length;

        for (int i = 0; i < n; i++) {
            map.put(nums[i], i);
        }

        for (int[] operation : operations) {
            int oldVal = operation[0];
            int newVal = operation[1];

            int index = map.get(oldVal);
            nums[index] = newVal;
            map.put(newVal, index);
        }

        return nums;
    }
}