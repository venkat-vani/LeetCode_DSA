
import java.util.HashMap;

class Solution {
    public int minSubarray(int[] nums, int p) {

        int n = nums.length;
        long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        int rem = (int)(totalSum % p);

        if (rem == 0) {
            return 0;
        }

        HashMap<Integer, Integer> map = new HashMap<>(n + 1);

        map.put(0, -1);

        long prefixSum = 0;
        int minLen = n;

        for (int i = 0; i < n; i++) {

            prefixSum += nums[i];

            int currentRem = (int)(prefixSum % p);

            int targetRem = (currentRem - rem + p) % p;

            if (map.containsKey(targetRem)) {
                minLen = Math.min(minLen, i - map.get(targetRem));
            }

            map.put(currentRem, i);
        }

        return minLen == n ? -1 : minLen;
    }
}
