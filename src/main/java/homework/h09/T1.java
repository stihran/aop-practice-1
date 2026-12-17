package homework.h09;

// base
// https://leetcode.com/problems/number-of-good-pairs/
public class T1 {
  class Solution {
    public int numIdenticalPairs(int[] A) {
      int ans = 0, cnt[] = new int[101];
      for (int a : A) {
        ans += cnt[a]++;
      }
      return ans;
    }
  }
}
