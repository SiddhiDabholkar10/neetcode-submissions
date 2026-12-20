class Solution:
    def countEqualOrLess(self, matrix: List[List[int]], target: int) -> int:
        count = 0
        n = len(matrix)
        row = n-1
        col = 0
        while(row>=0 and col<n):
            if(matrix[row][col] <= target):
                count += row + 1
                col +=1
            else:
                row -=1 
        return count

    def kthSmallest(self, matrix: List[List[int]], k: int) -> int:
        n = len(matrix)
        low = matrix[0][0]
        high = matrix[n-1][n-1]
        while(low<=high):
            mid = (low+high)//2
            count = self.countEqualOrLess(matrix, mid)
            if(count >= k):
                #the count of numbers smaller that mid is greater than or equal to target k
                #we need to move mid to smaller
                high = mid-1
            else:
                low = mid + 1
        return low
