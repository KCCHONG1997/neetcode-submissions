class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        h = {}

        for char in s:
            if char not in h:
                h[char] = 1
            else: 
                h[char]+=1
        
        for char in t:
            if char not in h:
                return False
            else:
                h[char]-=1
                if h[char] < 0:
                    return False
        
        for val in h.values():
            if val != 0:
                return False
        
        
        return True