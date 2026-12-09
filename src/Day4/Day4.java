package Day4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class Day4 {

  static List<List<String>> codes = new ArrayList<>();

  static void main() throws IOException {
    try (BufferedReader br = new BufferedReader(new FileReader("src/Day4/input.txt"))) {
      String line;
      while ((line = br.readLine()) != null) {
        codes.add(Arrays.stream(line.split("")).toList());
      }
    }

    List<String> options = List.of("r", "o", "y", "g", "b", "v");

    for (int i = 0; i < codes.size(); i++) {

    }
  }
}
