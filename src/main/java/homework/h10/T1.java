package homework.h10;

// base
// https://leetcode.com/problems/find-the-k-th-character-in-string-game-i/
public class T1 {
  class Solution {
    public char kthCharacter(int k) {
      return (char) ('a' + Integer.bitCount(k - 1));
    }
  }
}
