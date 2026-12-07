class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums.length == 0) return 0;
        int[] size = new int[nums.length];
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }
        int max = 1;
        for (int i = 0; i < nums.length; i++) {
            int n = nums[i];
            int l = 1;
            if (map.containsKey(n + 1)) {
                int nextIdx = map.get(n + 1);
                if (size[nextIdx] != 0) {
                    l = 1 + size[nextIdx];
                } else {
                    l = 1 + dfs(map, size, n + 1);
                }
            }
            size[i] = l;
            max = Math.max(max, l);
        }
        return max;
    }

    private int dfs(Map<Integer, Integer> map, int[] size, int st) {
        if (!map.containsKey(st + 1)) return 1;
        int nextIdx = map.get(st + 1);
        if (size[nextIdx] != 0) {
            return 1 + size[nextIdx];
        }
        int idx = map.get(st);
        size[idx] = 1 + dfs(map, size, st + 1);
        return size[idx];
    }
}