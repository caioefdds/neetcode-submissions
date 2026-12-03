class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> previousVisited = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int diffValue = target - nums[i];

            if (previousVisited.containsKey(diffValue)) {
                return new int[]{previousVisited.get(diffValue), i};
            }

            previousVisited.put(nums[i], i);
        }

        return new int[]{-1, -1};
    }
}
