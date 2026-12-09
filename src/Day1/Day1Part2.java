package Day1;

import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Day1Part2 {
  static void main() throws IOException {
    FileReader fr = new FileReader("src/Day1/input.txt");
    Map<Integer, Integer> map = new HashMap<>();
    List<String> lines = fr.readAllLines();
    for (String line : lines) {
      Integer num = Integer.parseInt(line);
      map.compute(num, (key, value) -> value == null ? 1 : value + 1);
    }
    Set<Map.Entry<Integer, Integer>> entries = map.entrySet();
    List<Map.Entry<Integer, Integer>> sortedEntries =
        entries.stream().sorted(Map.Entry.comparingByValue()).toList();
    System.out.println(
        sortedEntries.get(0).getKey()
            * sortedEntries.get(1).getKey()
            * sortedEntries.get(2).getKey());
  }
}
