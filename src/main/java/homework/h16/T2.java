package homework.h16;

// base
// https://leetcode.com/problems/find-the-town-judge/
public class T2 {
  class Solution {
    public int findJudge(int N, int[][] trust) {
      int[] Trusted = new int[N + 1];
      for (int[] person : trust) {
        Trusted[person[0]]--;
        Trusted[person[1]]++;
      }
      for (int i = 1; i < Trusted.length; i++) {
        if (Trusted[i] == N - 1) return i;
      }
      return -1;
    }
  }
}
