import heapq
class Solution:
    def findClosestElements(self, arr: List[int], k: int, x: int) -> List[int]:
        heap = []
        for i in range(len(arr)):
            dist = abs(arr[i]-x)
            if(len(heap) < k):
                heapq.heappush(heap,(-dist, arr[i]))
            elif(dist < -heap[0][0]):
                heapq.heappushpop(heap,(-dist,arr[i]))
        result = []
        
        while(heap):
            result.append(heapq.heappop(heap)[1])
      
        result.sort()
        return result
