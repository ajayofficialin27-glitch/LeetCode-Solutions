class Solution {
    public int[] shuffle(int[] nums, int n) {
        int[] r = new int[2* n];
        int first_array1 = 0;
        int first_array2 = n;
        for (int c = 0; c < 2 * n; c += 2) {
            r[c] = nums[first_array1];
            r[c + 1] = nums[first_array2];
            first_array1 += 1;
            first_array2 += 1;
        }
        return r;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna