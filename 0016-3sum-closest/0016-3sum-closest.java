import java.util.Arrays;

class Solution {
    public int threeSumClosest(int[] nums, int target) {
        // Sort the array to apply the two-pointer technique.
        Arrays.sort(nums);

        // Initialize answer with the sum of the first three elements.
        // This provides a baseline to compare other sums.
        int ans = nums[0] + nums[1] + nums[2];

        // Iterate over each number, treating it as the first element of the triplet.
        for (int i = 0; i < nums.length - 2; i++) {
            int ptr1 = i + 1;                // Left pointer starts just after i.
            int ptr2 = nums.length - 1;      // Right pointer starts at the end of the array.

            // Move the two pointers towards each other to explore all possible pairs.
            while (ptr1 < ptr2) {
                int sum = nums[i] + nums[ptr1] + nums[ptr2];

                // Update answer if this sum is closer to the target.
                if (Math.abs(sum - target) < Math.abs(ans - target)) {
                    ans = sum;
                }

                // If exact match found, we can return immediately.
                if (sum == target) {
                    return sum;
                } else if (sum > target) {
                    // Sum too large, decrease it by moving the right pointer left.
                    ptr2--;
                } else {
                    // Sum too small, increase it by moving the left pointer right.
                    ptr1++;
                }
            }
        }

        // Return the closest sum found.
        return ans;
        // Time Complexity: O(n^2) after sorting (overall O(n log n) + O(n^2) = O(n^2)).
        // Space Complexity: O(1) extra space (in-place sorting may use O(log n) stack space).
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna