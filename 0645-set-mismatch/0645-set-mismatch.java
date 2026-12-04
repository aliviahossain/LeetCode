
class Solution {
    public int[] findErrorNums(int[] nums) {
        int xor = 0;

        // XOR all array elements and numbers from 1 to n
        for (int i = 0; i < nums.length; i++) {
            xor ^= nums[i];
            xor ^= (i + 1);
        }

        // Find the rightmost set bit
        int bit = xor & -xor;

        int a = 0, b = 0;

        // Divide numbers into two groups
        for (int i = 0; i < nums.length; i++) {
            if ((nums[i] & bit) != 0)
                a ^= nums[i];
            else
                b ^= nums[i];

            if (((i + 1) & bit) != 0)
                a ^= (i + 1);
            else
                b ^= (i + 1);
        }

        // Identify duplicate and missing
        for (int num : nums) {
            if (num == a)
                return new int[]{a, b};
            if (num == b)
                return new int[]{b, a};
        }

        return new int[]{0, 0};
    }
}
