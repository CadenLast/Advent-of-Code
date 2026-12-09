package Day2;

import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Day2 {
  static void main() throws IOException {
    FileReader fr = new FileReader("src/Day2/input.txt");
    List<String> path = List.of("r", "o", "y", "g", "b", "v");
    Integer totalDistance = 0;
    while (fr.ready()) {
      totalDistance++;
      String nextStop = String.valueOf((char) fr.read());
      while (!Objects.equals(path.get(totalDistance % 6), nextStop)) {
        totalDistance++;
      }
    }
    System.out.println(totalDistance);
  }
}
