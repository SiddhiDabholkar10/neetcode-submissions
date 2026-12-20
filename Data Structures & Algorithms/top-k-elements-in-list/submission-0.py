class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        freqMap = {}
        for num in nums:
            freqMap[num] = freqMap.get(num,0) + 1
        minHeap = []
        for num, freq in freqMap.items():
            if(len(minHeap) < k):
                heapq.heappush(minHeap,(freq,num))
            elif (freq > minHeap[0][0]):
                heapq.heapreplace(minHeap,(freq,num))
        result = []
        for i in range (0,k):
            result.append(minHeap[i][1])
        return result

        