class Solution {
    public int thirdMax(int[] nums) {
       Long[] top = new Long[3]; // [1st max, 2nd max, 3rd max]

        for (int num : nums) {
            long val = num;

            // Skip duplicates already in top 3
            if ((top[0] != null && val == top[0]) ||
                (top[1] != null && val == top[1]) ||
                (top[2] != null && val == top[2])) {
                continue;
            }

            if (top[0] == null || val > top[0]) {
                top[2] = top[1];
                top[1] = top[0];
                top[0] = val;
            } else if (top[1] == null || val > top[1]) {
                top[2] = top[1];
                top[1] = val;
            } else if (top[2] == null || val > top[2]) {
                top[2] = val;
            }
        }

        return top[2] != null ? top[2].intValue() : top[0].intValue();
    }
}