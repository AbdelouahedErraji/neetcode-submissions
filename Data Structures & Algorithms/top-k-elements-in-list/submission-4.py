class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        frequency = {}
        min_heap = []
        topk = []
        for i in nums:
            frequency[i] = frequency[i] + 1 if i in frequency else 1

        for key, v in frequency.items():
            heapq.heappush(min_heap, (v, key))

        for i in range(len(min_heap) - k):
            heapq.heappop(min_heap)

        for i in min_heap:
            topk.append(i[1])
        return topk