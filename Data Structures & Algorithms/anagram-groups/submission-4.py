class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        h = {}
        ans = []
        counter = 0
        for s in strs:
            ss = ''.join(sorted(s))
            if ss not in h:
                h[ss] = counter
                ans.append([s])
                counter+=1
            else:
                ans[h[ss]].append(s)
        # print(ans)
        return ans