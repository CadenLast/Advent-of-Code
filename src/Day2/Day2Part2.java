package Day2;

import java.io.FileReader;
import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class Day2Part2 {
  static void main() throws IOException {
    FileReader fr = new FileReader("src/Day2/input.txt");
    List<String> order = List.of("r", "o", "y", "g", "b", "v");
    List<String> preferredOrder = List.of("r", "v", "b", "g", "y", "o");
    String totalInstructions = fr.readAllAsString();
    List<String> instructionsList = new java.util.ArrayList<>(List.of(totalInstructions.split("")));
    instructionsList.sort(Comparator.comparing(preferredOrder::indexOf));
    Integer totalDistance = 0;
    for (String nextStop : instructionsList) {
      totalDistance++;
      while (!Objects.equals(order.get(totalDistance % 6), nextStop)) {
        totalDistance++;
      }
    }
    System.out.println(totalDistance);
  }

  // Cheater way 6115
  //    public static void main(String[] args) throws IOException {
  //        FileReader fr = new FileReader("src/Day2/input.txt");
  //        String totalInstructions = fr.readAllAsString();
  //        System.out.println((totalInstructions.length() * 6) - 5);
  //    }
}
