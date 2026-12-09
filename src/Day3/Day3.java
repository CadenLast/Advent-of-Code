package Day3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public class Day3 {

  static List<List<String>> grid = new ArrayList<>();

  static void main() throws IOException {
    try (BufferedReader br = new BufferedReader(new FileReader("src/Day3/input.txt"))) {
      String line;
      while ((line = br.readLine()) != null) {
        grid.add(Arrays.stream(line.split("")).toList());
      }
    }
    Integer squareCount = 0;

    // Cheating way
    //        for (int i = 0; i < grid.size(); i++) {
    //            for (int j = 0; j < grid.get(i).size(); j++) {
    //                if (!isTree(i, j)) {
    //                    continue;
    //                }
    //                int width = 1;
    //                while (i + width < grid.size() && j + width < grid.get(i).size()) {
    //                    if (isTree(i + width, j) && isTree(i, j + width) && isTree(i + width, j +
    // width)) {
    //                        squareCount++;
    //                    }
    //                    width++;
    //                }
    //            }
    //        }

    List<List<Integer>> trees = new ArrayList<>();
    for (int i = 0; i < grid.size(); i++) {
      List<Integer> treeIndexes = findTreeIndexesInRow(grid.get(i));
      trees.add(treeIndexes);
    }

    for (int row = 0; row < trees.size(); row++) {
      for (int i = 0; i < trees.get(row).size(); i++) {
        for (int j = i + 1; j < trees.get(row).size(); j++) {
          int x1 = trees.get(row).get(i);
          int x2 = trees.get(row).get(j);
          int sideLength = x2 - x1;
          int y1 = row;
          int y2 = row + sideLength;

          if (isTree(x1, y2) && isTree(x2, y2)) {
            squareCount++;
          }
        }
      }
    }
    System.out.println(squareCount);
  }

  private static Boolean isTree(int x, int y) {
    if (y >= grid.size() || x >= grid.get(y).size()) {
      return false;
    }
    return grid.get(y).get(x).equals("#");
  }

  private static List<Integer> findTreeIndexesInRow(List<String> row) {
    List<Integer> indexes = new ArrayList<>();
    for (int i = 0; i < row.size(); i++) {
      if (Objects.equals(row.get(i), "#")) {
        indexes.add(i);
      }
    }
    return indexes;
  }
}
