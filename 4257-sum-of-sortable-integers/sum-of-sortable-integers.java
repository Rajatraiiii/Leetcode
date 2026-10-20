import java.util.Arrays;

class Solution {
    public int sortableIntegers(int[] nums) {
        int n = nums.length;
        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        int ans = 0;
        int[] freq = new int[100001];

        for (int k = 1; k <= n; k++) {
            if (n % k != 0) {
                continue;
            }

            boolean valid = true;

            for (int start = 0; start < n && valid; start += k) {
                int descents = 0;

                // Check whether this block is a cyclic
                // rotation of a non-decreasing sequence.
                for (int j = 0; j < k; j++) {
                    int current = nums[start + j];
                    int next = nums[start + (j + 1) % k];

                    if (current > next) {
                        descents++;
                    }
                }

                if (descents > 1) {
                    valid = false;
                    break;
                }

                // Check whether this block contains exactly
                // the elements required at these sorted positions.
                for (int j = 0; j < k; j++) {
                    freq[nums[start + j]]++;
                    freq[sorted[start + j]]--;
                }

                for (int j = 0; j < k; j++) {
                    if (freq[nums[start + j]] != 0) {
                        valid = false;
                        break;
                    }
                }

                // Reset frequency counts for the block.
                for (int j = 0; j < k; j++) {
                    freq[nums[start + j]] = 0;
                    freq[sorted[start + j]] = 0;
                }
            }

            if (valid) {
                ans += k;
            }
        }

        return ans;
    }
}