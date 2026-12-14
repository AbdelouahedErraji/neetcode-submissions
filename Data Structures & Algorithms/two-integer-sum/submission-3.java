class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> tracker = new HashMap<>();
        for(int i = 0; i < nums.length; i++) {
            if(tracker.containsKey(target - nums[i])) {
                int j = tracker.get(target - nums[i]);
                int[] val = i < j ? new int[]{i, j} : new int[]{j, i};
                return val;
            } 
            tracker.put(nums[i], i);
        }
        return null;
    }
}
