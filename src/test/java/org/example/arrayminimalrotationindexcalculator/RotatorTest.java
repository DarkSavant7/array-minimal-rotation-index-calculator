package org.example.arrayminimalrotationindexcalculator;

import static org.example.arrayminimalrotationindexcalculator.TestUtil.ascii;
import static org.example.arrayminimalrotationindexcalculator.TestUtil.makeInput;
import static org.junit.jupiter.api.Assertions.*;

import java.io.InputStream;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.MethodSource;

class RotatorTest {

  @ParameterizedTest(name = "case {index}: n={0}, s=\"{1}\", sep={2}, expectedValue={3}")
  @CsvFileSource(resources = "/minimal_rotation_cases.csv", numLinesToSkip = 1)
  void testCsvCasesFromFile(int n, String s, int sepFlag, int expectedValue) throws Exception {
    // Safety: ensure n matches the actual string length from CSV
    if (n != s.length()) {
      throw new IllegalArgumentException("CSV row has inconsistent n and s.length(): n=" + n + ", |s|=" + s.length());
    }

    byte[] data = ascii(s);
    InputStream is = makeInput(n, data, sepFlag == 1);

    InputStream prev = System.in;
    try {
      System.setIn(is);
      int got = Rotator.minimalRotation();
      assertEquals(expectedValue, got, "Mismatch for s=\"" + s + "\"");
    } finally {
      System.setIn(prev);
    }
  }

  // Provide test cases programmatically instead of via CSV.
  // Each case mirrors the CSV columns: (n, s, sepFlag, expectedValue).
  static Stream<Arguments> minimalRotationCases() {
    int targetCount = 100;
    List<String> strings = Utils.buildStrings(targetCount, 10000000);

    return IntStream.range(0, strings.size())
        .mapToObj(i -> {
          String s = strings.get(i);
          int n = s.length();
          int sepFlag = i % 2; // alternate 0/1 to test both input modes
          int expectedValue = Utils.expectedMinRotationIndex(Utils.ascii(s));
          return Arguments.of(n, s, sepFlag, expectedValue);
        });
  }

  @ParameterizedTest(name = "case {index}: n={0}, s=\"{1}\", sep={2}, expectedValue={3}")
  @MethodSource("minimalRotationCases")
  void testCsvCasesProgrammed(int n, String s, int sepFlag, int expectedValue) throws Exception {
    if (n != s.length()) {
      throw new IllegalArgumentException(
          "Generated case has inconsistent n and s.length(): n=" + n + ", |s|=" + s.length());
    }

    byte[] data = ascii(s);
    InputStream is = makeInput(n, data, sepFlag == 1);

    InputStream prev = System.in;
    try {
      System.setIn(is);
      int got = Rotator.minimalRotation();
      assertEquals(expectedValue, got, "Mismatch for s=\"" + s + "\"");
    } finally {
      System.setIn(prev);
    }
  }
}