class Solution:
    def groupAnagrams(self, strs: List[str]) -> List[List[str]]:
        h = defaultdict(list)

        for word in strs:
            key = "".join(sorted(word))
            h[key].append(word)
        return list(h.values())