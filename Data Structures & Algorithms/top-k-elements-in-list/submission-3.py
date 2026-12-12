class Solution:
    def topKFrequent(self, nums: List[int], k: int) -> List[int]:
        h = {}
        ans = []
        for n in nums:
            if n not in h:
                h[n] = 1
            else:
                h[n] += 1
        
        top2 = sorted(h, key=h.get, reverse=True)[:k]    
        return top2