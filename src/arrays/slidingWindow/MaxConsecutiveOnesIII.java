package arrays.slidingWindow;

// https://leetcode.com/problems/max-consecutive-ones-iii/description/
public class MaxConsecutiveOnesIII {
    public int longestOnes(int[] nums, int k) {
        int left =0;
        int z = k;
        int max =0;
        for (int right = 0; right < nums.length; right++) {
            if (nums[right]==0){
                z-=1;
            }
            while (z<0){
                if (nums[left]==0) z++;
                left++;
            }
            max = Math.max(max, right-left+1);
        }
        return max;
    }

    public static void main(String[] args) {
        MaxConsecutiveOnesIII solution = new MaxConsecutiveOnesIII();

        System.out.println(solution.longestOnes(new int[]{1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0}, 2)); // Expected: 6
        System.out.println(solution.longestOnes(new int[]{0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1}, 3)); // Expected: 10
    }
}
