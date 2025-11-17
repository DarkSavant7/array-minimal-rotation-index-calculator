package org.example.arrayminimalrotationindexcalculator;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class Utils {

  public static void main(String[] args) throws Exception {
    final int defaultCount = 100;
    if (args.length == 0) {
      writeCsvToFile(Paths.get("src/test/resources/minimal_rotation_cases.csv"), defaultCount);
    } else if (args.length == 1) {
      writeCsvToFile(args[0], defaultCount);
    } else {
      int count = Integer.parseInt(args[1]);
      writeCsvToFile(args[0], count);
    }
  }

  // Build a diverse deterministic set of ASCII test strings (no whitespace, no commas).
  // We cap the list to 'targetCount' unique strings preserving insertion order.
  public static List<String> buildStrings(int targetCount, int bound) {
    Set<String> uniq = new LinkedHashSet<>();

    String[] seeds = new String[]{
        "a", "b", "z",
        "aa", "bb", "zz",
        "ab", "ba",
        "aba", "bab", "aaa", "zzz",
        "abba", "baab", "baba", "abab",
        "abc", "cab", "bca",
        "abcde", "bcdea", "cdeab", "edcba",
        "baaaa", "cbacab", "zzz", "x",
        "aaaaa", "aaaab", "aaaba", "aabaa", "abaaa",
        "abacaba", "abaaba", "aabaca", "azaza", "zazaa",
        "mississippi", "banana", "coconut", "abracadabra",
        "qwerty", "ytrewq",
        "aaaaab", "baaaba", "aabaaab", "aaabaaa",
        "xyzxyz", "xyzzxy", "zzxyzz",
        "abcdabcd", "bcdabcda", "cdabcdab",
        "abababab", "bcbcbc", "cccccc",
    };
    for (String s : seeds) {
      if (uniq.size() >= targetCount) {
        break;
      }
      uniq.add(s);
    }

    // Fill with random-like strings over {'a','b','c','d','e','x','y','z'} (deterministic seed)
    if (uniq.size() < targetCount) {
      Random rnd = new Random(123456789L);
      char[] alphabet = "abcdexyz".toCharArray();
      while (uniq.size() < targetCount) {
        int len = 1 + rnd.nextInt(bound); // lengths in [1..10000000]
        StringBuilder sb = new StringBuilder(len);
        for (int i = 0; i < len; i++) {
          sb.append(alphabet[rnd.nextInt(alphabet.length)]);
        }
        uniq.add(sb.toString());
      }
    }

    return new ArrayList<>(uniq);
  }

  // Compute the minimal rotation index using Booth’s algorithm over unsigned bytes (0..255).
  public static int expectedMinRotationIndex(byte[] s) {
//    int n = s.length;
//    if (n == 0) {
//      return 0;
//    }
//    int i = 0, j = 1, k = 0;
//    while (i < n && j < n && k < n) {
//      int a = s[(i + k) % n] & 0xFF;
//      int b = s[(j + k) % n] & 0xFF;
//      if (a == b) {
//        k++;
//      } else if (a > b) {
//        i = i + k + 1;
//        if (i == j) {
//          i++;
//        }
//        k = 0;
//      } else {
//        j = j + k + 1;
//        if (i == j) {
//          j++;
//        }
//        k = 0;
//      }
//    }
//    return Math.min(i, j);
    return SlowNaiveRotator.minRotationIndex(s);
  }

  public static byte[] ascii(String s) {
    return s.getBytes(StandardCharsets.US_ASCII);
  }

  // Write CSV directly to a file (creating parent dirs if needed).
  // CSV header: n,s,sep,expectedValue
  public static void writeCsvToFile(Path outPath, int targetCount) throws IOException {
    List<String> cases = buildStrings(targetCount, 4096);//4096 is csv parser from junit max:)
    if (outPath.getParent() != null) {
      Files.createDirectories(outPath.getParent());
    }
    try (BufferedWriter bw = Files.newBufferedWriter(outPath, StandardCharsets.US_ASCII);
        PrintWriter out = new PrintWriter(bw)) {
      out.println("n,s,sep,expectedValue");
      for (int i = 0; i < cases.size(); i++) {
        String s = cases.get(i);
        int n = s.length();
        int sep = (i % 2); // alternate 0/1 to test both input modes
        int expected = expectedMinRotationIndex(ascii(s));
        // Strings contain no commas/whitespace by construction; safe to print raw.
        out.println(n + "," + s + "," + sep + "," + expected);
      }
    }
  }

  // Convenience overload accepting a string path.
  public static void writeCsvToFile(String outFile, int targetCount) throws IOException {
    writeCsvToFile(Paths.get(outFile), targetCount);
  }
}
