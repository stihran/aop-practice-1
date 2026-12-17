package homework.h02;

// base
// https://leetcode.com/problems/add-digits/description/
public class T1 {
  class Solution {
    public int addDigits(int num) {
      if (num == 0) return 0;
      else if (num % 9 == 0) return 9;
      else return num % 9;
    }
  }
}
