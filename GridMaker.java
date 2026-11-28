import com.github.freva.asciitable.AsciiTable;
import com.diogonunes.jcolor.Attribute;
import static com.diogonunes.jcolor.Ansi.colorize;
import java.util.Random;
import java.util.ArrayList;
public class GridMaker {
    private ArrayList<String> wordList;
    private String[][] finishedGrid;
    private int size = 8;
    private String[][] letterGrid;
    public GridMaker(ArrayList<String> wordList) {
        this.wordList = wordList;
    }
    public int getSize() {
        return size;
    }
    public String[][] getLetters() {
        return letterGrid;
    }
    public void makeGrid() {
    String[] words = wordList.toArray(new String[0]);
    String[][] grid = new String[size][size];
    Random random = new Random();
    int[][] directions = {
        {0, 1},   // right
        {0, -1},  // left
        {1, 0},   // down
        {-1, 0},  // up
        {1, 1},   // down-right
        {1, -1},  // down-left
        {-1, 1},  // up-right
        {-1, -1}  // up-left
    };
    for (String word : words) {
            boolean placed = false;
            for (int attempt = 0; attempt < 1000 && !placed; attempt++) {
                int[] d = directions[random.nextInt(directions.length)];
                int row = random.nextInt(size);
                int col = random.nextInt(size);
                placed = fits(grid, word, row, col, d);
                if (placed) {
                    for (int i = 0; i < word.length(); i++) {
                        grid[row + i * d[0]][col + i * d[1]] = word.substring(i, i + 1);
                    }
                }
            }
            if (!placed) {
                System.out.println("Could not place " + word);
                wordList.remove(word);
            };
        }        
        // Fill the empty cells with random letters
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (grid[r][c] == null) {
                    grid[r][c] = String.valueOf((char) ('A' + random.nextInt(26)));
                }
            }
        }
        letterGrid = grid;
        String[][] coords = new String[size + 1][size + 1];
        char car = 'A';
        int num = 0;
        coords[0][0] = "";
        for (int i = 0; i < size; i++) {
            coords[i + 1][0] = String.valueOf(car);   // no color here
            car++;
        }
        for (int i = 0; i < size; i++) {
            coords[0][i + 1] = String.valueOf(num);   // no color here
            num++;
        }
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                coords[r + 1][c + 1] = grid[r][c];
            }
        }
        finishedGrid = coords;
    }
    
    // Checks whether a word can go at this spot in this direction
    static boolean fits(String[][] grid, String word, int row, int col, int[] d) {
        for (int i = 0; i < word.length(); i++) {
            int r = row + i * d[0];
            int c = col + i * d[1];
            if (r < 0 || c < 0 || r >= grid.length || c >= grid.length) return false;
            if (grid[r][c] != null && !grid[r][c].equals(word.substring(i, i + 1))) return false;
        }
        return true;
   }
       public void printGrid() {
        if (finishedGrid == null) {
            System.out.println("Make the grid first.");
            return;
        }

        System.out.println("WORD SEARCH");
        String yellowText = colorize("$0", Attribute.YELLOW_TEXT());
        String[] lines = AsciiTable.getTable(finishedGrid).split("\\R");
        for (int i = 0; i < lines.length; i++) {
            if (i == 1) {
                System.out.println(lines[i].replaceAll("[0-9]+", yellowText)); // top numbers
            } else {
                System.out.println(lines[i].replaceFirst("[A-Z]", yellowText)); // side letters
            }
        }
        System.out.println("Find: " + String.join(", ", wordList));
    }
}