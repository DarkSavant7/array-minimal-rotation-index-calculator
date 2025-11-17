package org.example.arrayminimalrotationindexcalculator;

import java.io.IOException;
import java.io.PrintWriter;

public class Rotator {

  public static void main(String[] args) throws Exception {

    int answer = minimalRotation();
    PrintWriter out = new PrintWriter(System.out);
    out.println(answer);
    out.flush();
  }

  static int minimalRotation() throws IOException {
    //~~1mb buf I think ok
    FastInput in = new FastInput(System.in, 1 << 20);

    int n = in.nextInt();
    if (n < 0) {
      throw new IllegalArgumentException("n must be non-negative");
    }

    // Allocate exactly n bytes for S. This is the only copy of S we store.
    byte[] s = new byte[n];

    // Read exactly n data bytes (0..255), ignoring any ASCII whitespace separators.
    // If the input uses the "no whitespace at all" variant, this loop just copies those bytes.
    // If the input uses "arbitrary whitespace separators", we skip them and keep only the data bytes.
    for (int idx = 0; idx < n; idx++) {
      int c = in.readNonSpaceByte();
      if (c == -1) {
        throw new IOException("Unexpected EOF while reading the byte stream; expected " + n + " bytes");
      }
      s[idx] = (byte) (c & 0xFF);
    }

    return minimalRotation(s);
  }

  /**
   * Booth's algorithm to find index of the lexicographically minimal rotation. Works in O(n) time, O(1) extra space (besides the input
   * array). We compare bytes as unsigned (0..255) by masking with & 0xFF.
   *
   * @param inputString
   * @return minimal rotation index
   */
  static int minimalRotation(byte[] inputString) {
    int inputLength = inputString.length;
    if (inputLength == 0) {
      return 0;
    }

    int candidate1 = 0;
    int candidate2 = 1;
    int currentOffset = 0;

    // Invariant:
    // - We compare rotations starting at i and j.
    // - currentOffset is how many equal characters we've seen so far.
    // - We never build S+S. We access via modulo n.
    while (candidate1 < inputLength && candidate2 < inputLength && currentOffset < inputLength) {
      int a = inputString[(candidate1 + currentOffset) % inputLength] & 0xFF;
      int b = inputString[(candidate2 + currentOffset) % inputLength] & 0xFF;
      if (a == b) {
        // Characters are equal; extend comparison window.
        currentOffset++;
      } else if (a > b) {
        // Rotation at i is lexicographically larger than rotation at j.
        // Skip all positions from i to i+currentOffset (inclusive) because any of them would share
        // the same prefix and be >= the worse rotation we just found.
        candidate1 = candidate1 + currentOffset + 1;
        if (candidate1 == candidate2) {
          candidate1++;  // ensure i and j are distinct indices
        }
        currentOffset = 0;            // reset window because candidates changed
      } else {
        // a < b: rotation at j is larger; skip its block.
        candidate2 = candidate2 + currentOffset + 1;
        if (candidate1 == candidate2) {
          candidate2++;
        }
        currentOffset = 0;
      }
    }
    // The minimal rotation is the smaller of the two candidates.
    return Math.min(candidate1, candidate2);
  }
}
