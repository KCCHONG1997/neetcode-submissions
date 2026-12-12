class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        mp = defaultdict(list)

        for str in strs:
            sortedStr = ''.join(sorted(str))
            mp[sortedStr].append(str)
        
        output = []

        for strList in mp.values():
            output.append(strList)
        
        return output