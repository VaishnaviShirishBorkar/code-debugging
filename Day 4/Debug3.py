import heapq

def findKthLargest(nums, k):
    heap = []
    for num in nums:
        heapq.heappush(heap, num)
        if len(heap) > k:
            heapq.heappop(heap)   # remove smallest, keep heap size = k
    return heap[0]   # top of min-heap is k-th largest

# Example
nums = [3,2,1,5,6,4]
k = 2
print(findKthLargest(nums, k))  # Output: 5
