
class Solution {
    public int findLHS(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Step 1: Store frequencies
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int ans = 0;

        for (int num : map.keySet()) {

            if (map.containsKey(num + 1)) {

                int count = map.get(num) + map.get(num + 1);

                ans = Math.max(ans, count);
            }
        }

        return ans;
    }
}
