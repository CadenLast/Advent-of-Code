package Day3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;

public class Day3Part2 {

  static List<List<String>> grid = new ArrayList<>();

  static void main() throws IOException {
    try (BufferedReader br = new BufferedReader(new FileReader("src/Day3/input.txt"))) {
      String line;
      while ((line = br.readLine()) != null) {
        grid.add(Arrays.stream(line.split("")).toList());
      }
    }
    Integer squareCount = 0;

    List<Coordinate> trees = findTreeCoordinates();

    for (int i = 0; i < trees.size() - 1; i++) {
      for (int j = i + 1; j < trees.size(); j++) {
        Coordinate tree1 = trees.get(i);
        Coordinate tree2 = trees.get(j);
        int xDist = tree2.getX() - tree1.getX();
        int yDist = tree2.getY() - tree1.getY();

        if (isTree(tree2.getX() - yDist, tree2.getY() + xDist)
            && isTree(tree1.getX() - yDist, tree1.getY() + xDist)) {
          squareCount++;
        }
      }
    }
    //Divide by 2 because it double count tree1 and tree2 as vertexes 1+2 and vertexes 2+3
    System.out.println(squareCount/2);
  }

  private static Boolean isTree(int x, int y) {
    if (y < 0 || x < 0 || y >= grid.size() || x >= grid.get(y).size()) {
      return false;
    }
    return grid.get(y).get(x).equals("#");
  }

  private static List<Coordinate> findTreeCoordinates() {
    List<Coordinate> coordinates = new ArrayList<>();
    for (int i = 0; i < grid.size(); i++) {
      for (int j = 0; j < grid.get(i).size(); j++) {
        if (isTree(j, i)) {
          Coordinate coordinate = new Coordinate(j, i);
          coordinates.add(coordinate);
        }
      }
    }
    return coordinates;
  }
}

@AllArgsConstructor
@Data
class Coordinate {
  public Integer x;
  public Integer y;
}
