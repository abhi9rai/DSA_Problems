class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // Store each number with its index
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Perform replacement operations
        for (int[] op : operations) {
            int index = map.get(op[0]);

            nums[index] = op[1];

            map.remove(op[0]);
            map.put(op[1], index);
        }

        return nums;
    }
}
