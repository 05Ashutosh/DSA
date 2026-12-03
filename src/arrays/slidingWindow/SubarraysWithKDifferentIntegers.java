package arrays.slidingWindow;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

// https://leetcode.com/problems/subarrays-with-k-different-integers/description/
public class SubarraysWithKDifferentIntegers {
//    public int subarraysWithKDistinct(int[] nums, int k) {
//        int n = nums.length;
//        int count =0;
//        for (int i = 0; i < n; i++) {
//            Set<Integer> distinct = new HashSet<>();
//            for (int j = i; j < n; j++) {
//                distinct.add(nums[j]);
//                if (distinct.size()==k){
//                    count++;
//                }else if (distinct.size()>k){
//                    break;
//                }
//            }
//        }
//        return count;
//    }


    public int subarraysWithKDistinct(int[] nums, int k) {
        return atMostK(nums, k) - atMostK(nums, k - 1);
    }

    private int atMostK(int[] nums, int k) {
//        if (k < 0) return 0;
//        Map<Integer, Integer> freq = new HashMap<>();
//        int left = 0;
//        int count = 0;
//        for (int right = 0; right < nums.length; right++) {
//            freq.put(nums[right], freq.getOrDefault(nums[right], 0) + 1);
//
//            while (freq.size() > k) {
//                int leftVal = nums[left];
//                freq.put(leftVal, freq.get(leftVal) - 1);
//                if (freq.get(leftVal) == 0) {
//                    freq.remove(leftVal);
//                }
//                left++;
//            }
//
//            count += right - left + 1;
//        }
//        return count;

//        if if k, k-1
        if (k < 0) return 0;
        Map<Integer, Integer> freq = new HashMap<>();
        int left = 0;
        int count = 0;
        for (int right = 0; right < nums.length; right++) {
            freq.put(nums[right], freq.getOrDefault(nums[right], 0) + 1);
            while (freq.size() > k) {
                int leftVal = nums[left];
                if (freq.get(leftVal) == 0) {
                    freq.remove(leftVal);
                }
            }
            count += right - left + 1;
        }
        return count;
    }

    public static void main(String[] args) {
        SubarraysWithKDifferentIntegers solution = new SubarraysWithKDifferentIntegers();

        System.out.println(solution.subarraysWithKDistinct(new int[]{1, 2, 1, 2, 3}, 2)); // Expected: 7
        System.out.println(solution.subarraysWithKDistinct(new int[]{1, 2, 1, 3, 4}, 3)); // Expected: 3
    }
}
