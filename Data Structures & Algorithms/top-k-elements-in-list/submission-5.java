class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        for (int num : nums) {
            hm.put(num, hm.getOrDefault(num, 0) + 1);
        }

        List<Integer> topLarge = new ArrayList<>();   // stores keys

        for (int key : hm.keySet()) {
            if (topLarge.size() < k) {
                topLarge.add(key);
            } else {
                // find the weakest in topLarge
                int minIdx = 0;
                for (int i = 1; i < topLarge.size(); i++) {
                    if (hm.get(topLarge.get(i)) < hm.get(topLarge.get(minIdx))) {
                        minIdx = i;
                    }
                }
                // replace it if the current key is more frequent
                if (hm.get(key) > hm.get(topLarge.get(minIdx))) {
                    topLarge.set(minIdx, key);
                }
            }
        }

        return topLarge.stream().mapToInt(i -> i).toArray();
    }
}