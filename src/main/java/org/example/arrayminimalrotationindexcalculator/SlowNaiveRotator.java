package org.example.arrayminimalrotationindexcalculator;

public class SlowNaiveRotator {
  // Slow but simple reference implementation (O(n^2)):
  // Returns the index of the lexicographically minimal rotation (0-based).
  // We compare bytes as unsigned (0..255) to match the production code.
 public static int minRotationIndex(byte[] data) {
    int length = data.length;
    if (length == 0) return 0;
    int best = 0;
    for (int index = 1; index < length; index++) {
      if (cmpRotations(data, index, best) < 0) {
        best = index;
      }
    }
    return best;
  }

  // Compare rotation starting at index and rotation starting at bestIndex.
  // Returns negative/zero/positive for less/equal/greater.
  public static int cmpRotations(byte[] data, int index, int bestIndex) {
    int length = data.length;
    for (int k = 0; k < length; k++) {
      int a = data[(index + k) % length] & 0xFF;
      int b = data[(bestIndex + k) % length] & 0xFF;
      if (a != b) {
        return a - b;
      }
    }
    return 0;
  }
}
