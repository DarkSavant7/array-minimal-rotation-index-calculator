package org.example.arrayminimalrotationindexcalculator;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class TestUtil {

  // Helper: build input stream for minimalRotation(), which reads:
  //  - first line: integer n
  //  - then n data bytes (0..255); optionally separated by ASCII whitespace that must be ignored
  public static InputStream makeInput(int n, byte[] data, boolean withSeparators) throws Exception {
    ByteArrayOutputStream out = new ByteArrayOutputStream();
    // Write n and a newline
    out.write(Integer.toString(n).getBytes(StandardCharsets.US_ASCII));
    out.write('\n');
    if (withSeparators) {
      // Interleave data bytes with whitespace separators that the parser should ignore.
      // We cycle through ' ', '\n', '\t', '\r'.
      int[] seps = new int[]{' ', '\n', '\t', '\r'};
      for (int i = 0; i < n; i++) {
        out.write(data[i] & 0xFF);
        if (i + 1 < n) {
          out.write(seps[i % seps.length]);
        }
      }
    } else {
      // Write raw bytes back-to-back (no separators between them)
      out.write(data);
    }
    return new ByteArrayInputStream(out.toByteArray());
  }

  // Convenience: ASCII string to byte[]; used only for simple visible bytes (non-whitespace inside data)
  public static byte[] ascii(String s) {
    return s.getBytes(StandardCharsets.US_ASCII);
  }
}
