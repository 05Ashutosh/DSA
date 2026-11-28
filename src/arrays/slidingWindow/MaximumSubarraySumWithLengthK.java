package arrays.slidingWindow;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

// https://leetcode.com/problems/maximum-sum-of-distinct-subarrays-with-length-k/description/
public class MaximumSubarraySumWithLengthK {
    public long maximumSubarraySum(int[] nums, int k) {
        // Write your solution here
        int left = 0;
        long permanentMax = Long.MIN_VALUE;
        int sum = 0;
        Set<Integer> set = new HashSet<>();

        for (int right = 0; right < nums.length; right++) {
            while (set.contains(nums[right])) {
                set.remove(nums[left]);
                sum -= nums[left];
                left++;
            }
            set.add(nums[right]);
            sum += nums[right];

            if (right-left+1>k){
                set.remove(nums[left]);
                sum -= nums[left];
                left++;
            }

            if(right-left+1==k){
                permanentMax=Math.max(permanentMax,sum);
            }
        }
        return permanentMax;
    }

    public static void main(String[] args) {
        MaximumSubarraySumWithLengthK solution = new MaximumSubarraySumWithLengthK();

        System.out.println(solution.maximumSubarraySum(new int[]{1, 5, 4, 2, 9, 9, 9}, 3)); // Expected: 15
        System.out.println(solution.maximumSubarraySum(new int[]{4, 4, 4}, 3));             // Expected: 0
    }
}