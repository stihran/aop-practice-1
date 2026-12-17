package homework.h09;

import java.util.ArrayList;
import java.util.List;

// base
// https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/
public class T2 {
  class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
      List<Boolean> list = new ArrayList<>();
      int max = Integer.MIN_VALUE;
      for (int i = 0; i < candies.length; i++) {
        if (candies[i] > max) {
          max = candies[i];
        }
      }
      for (int i = 0; i < candies.length; i++) {
        if (candies[i] + extraCandies >= max) {
          list.add(true);
        } else {
          list.add(false);
        }
      }
      return list;
    }
  }
}
