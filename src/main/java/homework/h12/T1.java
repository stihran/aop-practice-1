package homework.h12;

import java.util.Arrays;

// base
// https://leetcode.com/problems/height-checker/
public class T1 {
  class Solution {
    public int heightChecker(int[] heights) {
      int[] sorted = Arrays.copyOf(heights, heights.length);
      Arrays.sort(sorted);
      int ans = 0;
      for (int i = 0; i < heights.length; i++) {
        if (heights[i] != sorted[i]) {
          ans++;
        }
      }
      return ans;
    }
  }
}
