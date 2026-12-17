package homework.h13;

// base
// https://leetcode.com/problems/first-bad-version/
public class T1 {
  public class VersionControl {
    boolean isBadVersion(int version) {
      return version >= 4;
    }

    public class Solution extends VersionControl {
      public int firstBadVersion(int n) {
        int f = 1, l = n;
        while (f <= l) {
          int m = f + (l - f) / 2;
          if (!isBadVersion(m)) {
            f = m + 1;
          } else {
            l = m - 1;
          }
        }
        return f;
      }
    }
  }
}
