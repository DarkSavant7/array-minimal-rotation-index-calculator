package org.example.arrayminimalrotationindexcalculator;

import java.io.IOException;
import java.io.InputStream;

/**
 * Fast buffered byte input without using Scanner or readLine(). It provides: - read(): raw byte [0..255] or -1 for EOF - nextInt(): reads
 * an ASCII decimal int, skipping all ASCII whitespace - readNonSpaceByte(): returns next non-whitespace byte (as int 0..255)
 */
public class FastInput {

  public static final int MAX_BYTE_VALUE = 0xFF;
  private final InputStream in;
  private final byte[] buffer;
  private int pointer = 0;
  private int len = 0;

  public FastInput(InputStream is, int bufSize) {
    this.in = is;
    this.buffer = new byte[bufSize];
  }

  /**
   * Read next ASCII integer (positive for this task), skipping leading whitespace.
   * @return next ASCII integer
   * @throws IOException
   */
  public int nextInt() throws IOException {
    int nextByte;
    do {
      nextByte = read();
      if (nextByte == -1) {
        throw new IOException("Unexpected EOF while reading n");
      }
    } while (isSpace(nextByte));

    int sign = 1;
    if (nextByte == '-') {
      sign = -1;
      nextByte = read();
    }

    int val = 0;
    // Note: we do not push back the first non-digit; the protocol after n is to read bytes,
    // and we will skip whitespace anyway when reading the byte stream.
    while (nextByte >= '0' && nextByte <= '9') {
      val = val * 10 + (nextByte - '0');
      nextByte = read();
    }
    return val * sign;
  }

  /**
   * Read the next non-whitespace byte from the stream (as int 0..255), or -1 on EOF. We ignore ASCII whitespace so that "arbitrary
   * whitespace separators" are discarded, as required by the statement.
   *
   * @return the next non-whitespace byte as int 0..255, or -1 on EOF
   * @throws IOException
   */
  public int readNonSpaceByte() throws IOException {
    int nextByte;
    do {
      nextByte = read();
      if (nextByte == -1) {
        return -1;
      }
    } while (isSpace(nextByte));
    return nextByte;
  }

  /**
   * Loads next block if needed and returns next byte as unsigned int [0..255], or -1 on EOF.
   *
   * @return the next byte as unsigned int [0..255], or -1 on EOF
   * @throws IOException
   */
  private int read() throws IOException {
    if (pointer >= len) {
      len = in.read(buffer);
      pointer = 0;
      if (len <= 0) {
        return -1;
      }
    }
    return buffer[pointer++] & MAX_BYTE_VALUE;
  }

  // ASCII whitespace: space(32), tab(9), LF(10), CR(13), FF(12), VT(11)
  private boolean isSpace(int nextByte) {
    return nextByte == 32 || (nextByte >= 9 && nextByte <= 13);
  }
}
