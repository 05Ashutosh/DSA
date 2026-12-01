package arrays.slidingWindow;

import java.util.*;

// https://leetcode.com/problems/sliding-window-maximum/description/
public class SlidingWindowMaximum {
//    public int[] maxSlidingWindow(int[] nums, int k) {
//       int [] ans = new int[nums.length-k+1];
//        for (int i = 0; i < nums.length-k; i++) {
//            int max = Integer.MIN_VALUE;
//            for (int j = i; j < i+3; j++) {
//                max = Math.max(nums[j],max);
//            }
//            ans[i]=max;
//        }
//        return ans;
//    }


//    public int[] maxSlidingWindow(int[] nums, int k) {
//        int n = nums.length;
//        int [] result = new int[n-k+1];
//
//        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
//                (a,b)->Integer.compare(b[0],a[0])
//        );
//
//        for (int i = 0; i < n; i++) {
//           maxHeap.offer(new int[]{nums[i],i});  // insert
// //           removing ont the top as we need the max which is not in that range. remove the index(element) which is outer then k.
//            while (!maxHeap.isEmpty() && maxHeap.peek()[1]<i-k){
//                maxHeap.poll();
//            }
//
//            if (i>=k-1){
//                result[i-k+1]=maxHeap.peek()[0];
//            }
//
//        }
//        return result;
//    }


    public int[] maxSlidingWindow(int[] nums, int k) {
        int [] result = new int [nums.length - k +1];
        Deque<Integer> qu = new ArrayDeque<>();

        for (int i = 0; i < nums.length; i++) {
//            remove the element which are out from the range
            while (!qu.isEmpty() && qu.peekFirst()<=i-k){
                qu.pollFirst();
            }

//            remove the element which are smaller last
            while (!qu.isEmpty() && nums[qu.peekLast()]<=nums[i]){
                qu.pollLast();
            }

            qu.offer(i);
            if (i>=k-1){
                result[i-k+1]=nums[qu.peekFirst()];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        SlidingWindowMaximum solution = new SlidingWindowMaximum();

        System.out.println(Arrays.toString(
                solution.maxSlidingWindow(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3)
        )); // Expected: [3, 3, 5, 5, 6, 7]

        System.out.println(Arrays.toString(
                solution.maxSlidingWindow(new int[]{1}, 1)
        )); // Expected: [1]
    }
}
