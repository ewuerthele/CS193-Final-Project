import com.github.freva.asciitable.AsciiTable;
import com.diogonunes.jcolor.Attribute;
import static com.diogonunes.jcolor.Ansi.colorize;
import java.util.Random;
import java.util.ArrayList;
public class GridMaker {
    private ArrayList<String> wordList;
    private String[][] finishedGrid;
    private int size = 8; // Set outside in case in future renditions I want to make the size customizable for users.
    private String[][] letterGrid;
    public GridMaker(ArrayList<String> wordList) {
        this.wordList = wordList;  // I finally understand constructor statements!
    }
    public int getSize() {
        return size;  // GridSolver needs to see the size to check if coordinates are valid.
    }
    public String[][] getLetters() {
        return letterGrid;  // Table of just the letters, pre-coordinates and pre-ascii table formatted. Easiest way to check where words are.
    }
    public void makeGrid() {
    String[] words = wordList.toArray(new String[0]);
    String[][] grid = new String[size][size];
    Random random = new Random();
    int[][] directions = { // So words can go all 8 directions. AI had to help me with this since I have little experience with random.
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
            for (int attempt = 0; attempt < 1000 && !placed; attempt++) {  // Words get 1000 attempts to be placed before the code gives up.
                int[] d = directions[random.nextInt(directions.length)];  // Formatted this way in case I want to remove directions.
                int row = random.nextInt(size);  
                int col = random.nextInt(size);
                placed = fits(grid, word, row, col, d);  // Fit checker is below this method.
                if (placed) {
                    for (int i = 0; i < word.length(); i++) {
                        grid[row + i * d[0]][col + i * d[1]] = word.substring(i, i + 1);  // Places the word in one letter at a time.
                    }
                }
            }
            if (!placed) {
                System.out.println("Could not place " + word);  // Error message for if all 1000 attempts failed.
                wordList.remove(word);
            };
        }        
        for (int r = 0; r < size; r++) {  // Fill the empty cells with random letters. AI helped with this too.
            for (int c = 0; c < size; c++) {
                if (grid[r][c] == null) {
                    grid[r][c] = String.valueOf((char) ('A' + random.nextInt(26)));
                }
            }
        }
        letterGrid = grid;  // This is where I am saving the naked letter grid before it gets formatted for the front end.
        String[][] coords = new String[size + 1][size + 1];
        char car = 'A';
        int num = 0;
        coords[0][0] = "";
        for (int i = 0; i < size; i++) {  // Making headers for the rows
            coords[i + 1][0] = String.valueOf(car);   
            car++;
        }
        for (int i = 0; i < size; i++) {  // Making headers for the columns
            coords[0][i + 1] = String.valueOf(num);   
            num++;
        }
        for (int r = 0; r < size; r++) {  // Adding in the rest of the grid that we already made.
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
            //  line above says if we reach the end of the grid we can't put the word there.
            if (grid[r][c] != null && !grid[r][c].equals(word.substring(i, i + 1))) return false;
        }  // line above says if there's already a letter there and it isn't the one we need, we can't put the word there.
        return true;
   }
       public void printGrid() {  // method for printing the grid since I do it every time a user enters a guess.
        if (finishedGrid == null) {
            System.out.println("Make the grid first.");
            return;
        }

        System.out.println("WORD SEARCH");
        String yellowText = colorize("$0", Attribute.YELLOW_TEXT());  //  Making the headers yellow since the grid is harder to read if it's all white.
        String[] lines = AsciiTable.getTable(finishedGrid).split("\\R");  //  I learned the libraries I used only come into effect when I want to print and don't actually save.
        for (int i = 0; i < lines.length; i++) {
            if (i == 1) {
                System.out.println(lines[i].replaceAll("[0-9]+", yellowText)); // top numbers (the whole row)
            } else {
                System.out.println(lines[i].replaceFirst("[A-Z]", yellowText)); // side letters (first one it sees)
            }
        }
        System.out.println("Find: " + String.join(", ", wordList));  // WordList is synced with GridSolver so the print statement updates when words are found
    }
}