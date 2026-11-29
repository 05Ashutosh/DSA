package arrays.slidingWindow;

// https://leetcode.com/problems/max-consecutive-ones/description/
public class MaxConsecutiveOnes {
    public int findMaxConsecutiveOnes(int[] nums) {
        int left =0;
        int length =0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right]==0){
                int max = right-left;
                length = Math.max(length, max);
                left = right+1;
            }
        }

        return Math.max(length, nums.length-left);
    }

    public static void main(String[] args) {
        MaxConsecutiveOnes solution = new MaxConsecutiveOnes();

        System.out.println(solution.findMaxConsecutiveOnes(new int[]{1, 1, 0, 1, 1, 1})); // Expected: 3
        System.out.println(solution.findMaxConsecutiveOnes(new int[]{1, 0, 1, 1, 0, 1})); // Expected: 2
    }
}