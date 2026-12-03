class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> valueMapping = new HashSet<>();

        for (int num : nums) {
            if (valueMapping.contains(num)) return true;
            valueMapping.add(num);
        }

        return false;
    }
}