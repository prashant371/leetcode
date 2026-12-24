
class Solution {
    public long subArrayRanges(int[] nums) {

        long sum = 0;

        for (int i = 0; i < nums.length; i++) {

            int small = nums[i];
            int big = nums[i];

            for (int j = i; j < nums.length; j++) {

                if (nums[j] < small) {
                    small = nums[j];
                }

                if (nums[j] > big) {
                    big = nums[j];
                }

                sum = sum + (long)(big - (long)small);
            }
        }

        return sum;
    }
}
