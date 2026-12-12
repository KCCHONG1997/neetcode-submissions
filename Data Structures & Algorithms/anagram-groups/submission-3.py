class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        mp = defaultdict(list)

        for s in strs:
            sortedStr = ''.join(sorted(s))
            mp[sortedStr].append(s)
        
        output = []

        for strList in mp.values():
            output.append(strList)
        
        return output