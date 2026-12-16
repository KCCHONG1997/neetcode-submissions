class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int num : nums) {
            count.put(num, count.getOrDefault(num, 0) + 1);
        }

        // System.out.print("count Map: ");
        // System.out.println(count);

        // System.out.print("buckets: ");
        // Use Array to minimize the Space Complexity
        List<Integer>[] buckets = new List[nums.length+1];
        for (int num : count.keySet()){
            int f = count.get(num);
            if(buckets[f] == null) {
                buckets[f] = new ArrayList<>();
            }
            buckets[f].add(num);
            // System.out.println(buckets[f]);
        }

        int[] answer = new int[k];
        int idx = 0;
        for (int f = nums.length; f > 0 && idx < k; f--){
            if (buckets[f] == null) continue;
            for (int num: buckets[f]){
                answer[idx++] = num;
                if (idx == k) break;
            }
        }
        return answer;
      
    }
}