package org.example.arrayminimalrotationindexcalculator;

public class SlowNaiveRotator {
  // Slow but simple reference implementation (O(n^2)):
  // Returns the index of the lexicographically minimal rotation (0-based).
  // We compare bytes as unsigned (0..255) to match the production code.
  static int minRotationIndex(byte[] s) {
    int n = s.length;
    if (n == 0) return 0;
    int best = 0;
    for (int i = 1; i < n; i++) {
      if (cmpRotations(s, i, best) < 0) {
        best = i;
      }
    }
    return best;
  }

  // Compare rotation starting at i and rotation starting at j.
  // Returns negative/zero/positive for less/equal/greater.
  static int cmpRotations(byte[] s, int i, int j) {
    int n = s.length;
    for (int k = 0; k < n; k++) {
      int a = s[(i + k) % n] & 0xFF;
      int b = s[(j + k) % n] & 0xFF;
      if (a != b) return a - b;
    }
    return 0;
  }
}
