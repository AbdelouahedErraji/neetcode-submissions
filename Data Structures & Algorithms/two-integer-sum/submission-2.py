class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        done = {}
        for i in range(len(nums)):
            if target - nums[i] not in done:
                done[nums[i]] = i
            else:
                return [i, done[target - nums[i]]] if i < done[target - nums[i]] else [done[target - nums[i]], i]