import java.util.ArrayList;
import com.diogonunes.jcolor.Attribute;
import static com.diogonunes.jcolor.Ansi.colorize;
public class GridSolver {
    private GridMaker grid;
    private ArrayList<String> wordList;
    private ArrayList<String> foundList;  // Prints out all the words at the end (and also in case I want to do something with found words in the future)
    private String[][] basicGrid;
    private int size;
    private char L1;  // L1 and N1 are the coordinates of the first letter of a proposed word
    private char N1;
    private char L2;  // L2 and N2 are the coordinates of the last letter (L = Letter, N = Number)
    private char N2;
    private String proposedWord = "";
    public GridSolver(GridMaker grid, ArrayList<String> wordList) {
        this.grid = grid;
        this.wordList = wordList;
        basicGrid = grid.getLetters();
        size = basicGrid.length;
        foundList = new ArrayList<>();
    }
    public void SolveGrid() {
        long startTime = System.nanoTime();
        while (wordList.size() != 0) {  // Keeps going until all words are found
            grid.printGrid();
            boolean validAnswer = false;
            while (!validAnswer) { 
                String coords = (IO.readln("Enter the first and last coordinates of a word.\nFor Example: A1B2\n")).toUpperCase();
                if (coords.length() == 4) {  // Clears out the first set of gibberish - valid proposals are four characters
                    L1 = Character.toUpperCase(coords.charAt(0));
                    N1 = coords.charAt(1);
                    L2 = Character.toUpperCase(coords.charAt(2));
                    N2 = coords.charAt(3);
                    if ((L1 >= 'A' && L1 < ('A' + size)) &&   //  The coordinates are legitimate places on the grid and not like Z9 or FM
                        (L2 >= 'A' && L2 < ('A' + size)) &&
                        (N1 >= 48 && N1 < size + 48) &&
                        (N2 >= 48 && N2 < size + 48)) {
                        if ((Math.abs(L1 - L2) == 0) ||  // Word could be there if its all the same row
                            (Math.abs(N1 - N2) == 0) ||  // or the same column
                            ((Math.abs(L1 - L2)) == (Math.abs(N1 - N2)))  // or along the same diagonal
                            ) {
                            validAnswer = true;
                        } else {
                            IO.println("  Coordinates are not along the same line. Please try again.");
                        }
                    } else {
                        IO.println("  Answer is in the wrong format. Please try again.");
                    }
                } else {
                    IO.println("  Answer is wrong length. Please try again.");
                }
            }
            if (L1 == L2 && N1 == N2) { // one-letter word
                proposedWord = String.valueOf(basicGrid[L1 - 65][N1 - 48]);  // 'A' is 65 in ascii, '0' is 48. This offsets that. In hindsight I should have offset it above :P
                if (wordList.contains(proposedWord)) {  
                    foundList.add(proposedWord);
                    wordList.remove(proposedWord);
                    IO.println("  You found " + proposedWord + "!");
                } else if (foundList.contains(proposedWord)) {
                    IO.println("  You already found " + proposedWord + ".");
                } else {
                    IO.println("  Sorry, " + proposedWord + " is not a word you need to find.");  //  this was originally just for testing but I thought it would be helpful for users to have
                }
                proposedWord = "";
            } else if (L1 == L2) {
                if (N2 > N1) {  // horizontal word left to right
                    for (int i = N1; i < N2 + 1; i++) {
                        proposedWord = proposedWord + basicGrid[L1 - 65][i - 48];  // Building a string of all the letters along a line.
                    }
                    if (wordList.contains(proposedWord)) {  
                        foundList.add(proposedWord);
                        wordList.remove(proposedWord);
                        IO.println("  You found " + proposedWord + "!");
                    } else if (foundList.contains(proposedWord)) {
                        IO.println("  You already found " + proposedWord + ".");
                    } else {
                        IO.println("  Sorry, " + proposedWord + " is not a word you need to find.");
                    }
                    proposedWord = "";
                } else {  // horizontal word right to left
                    for (int i = N1; i > N2 - 1; i--) {
                        proposedWord = proposedWord + basicGrid[L1 - 65][i - 48];
                    }
                    if (wordList.contains(proposedWord)) {  
                        foundList.add(proposedWord);
                        wordList.remove(proposedWord);
                        IO.println("  You found " + proposedWord + "!");
                    } else if (foundList.contains(proposedWord)) {
                        IO.println("  You already found " + proposedWord + ".");
                    } else {
                        IO.println("  Sorry, " + proposedWord + " is not a word you need to find.");
                    }
                    proposedWord = "";
                }
            } else if (N1 == N2) {
                if (L2 > L1) {  // vertical word top to bottom
                    for (int i = L1; i < L2 + 1; i++) {
                        proposedWord = proposedWord + basicGrid[i - 65][N1 - 48];
                    }
                    if (wordList.contains(proposedWord)) {  
                        foundList.add(proposedWord);
                        wordList.remove(proposedWord);
                        IO.println("  You found " + proposedWord + "!");
                    } else if (foundList.contains(proposedWord)) {
                        IO.println("  You already found " + proposedWord + ".");
                    } else {
                        IO.println("  Sorry, " + proposedWord + " is not a word you need to find.");
                    }
                    proposedWord = "";
                } else {  // vertical word bottom to top
                    for (int i = L1; i > L2 - 1; i--) {
                        proposedWord = proposedWord + basicGrid[i - 65][N1 - 48];
                    }
                    if (wordList.contains(proposedWord)) {  
                        foundList.add(proposedWord);
                        wordList.remove(proposedWord);
                        IO.println("  You found " + proposedWord + "!");
                    } else if (foundList.contains(proposedWord)) {
                        IO.println("  You already found " + proposedWord + ".");
                    } else {
                        IO.println("  Sorry, " + proposedWord + " is not a word you need to find.");
                    }
                    proposedWord = "";
                }
            } else if (L2 > L1) {
                if (N2 > N1) { // diagonal word top left to bottom right
                    for (int i = L1; i < L2 + 1; i++) {
                        proposedWord = proposedWord + basicGrid[i - 65][N1 + i - L1 - 48];  // the equation gets more complicated... this part took some work
                    }
                    if (wordList.contains(proposedWord)) {  
                        foundList.add(proposedWord);
                        wordList.remove(proposedWord);
                        IO.println("  You found " + proposedWord + "!");
                    } else if (foundList.contains(proposedWord)) {
                        IO.println("  You already found " + proposedWord + ".");
                    } else {
                        IO.println("  Sorry, " + proposedWord + " is not a word you need to find.");
                    }
                    proposedWord = "";
                } else {  // diagonal word top right to bottom left
                    for (int i = L1; i < L2 + 1; i++) {
                        proposedWord = proposedWord + basicGrid[i - 65][N1 - i + L1 - 48];
                    }
                    if (wordList.contains(proposedWord)) {  
                        foundList.add(proposedWord);
                        wordList.remove(proposedWord);
                        IO.println("  You found " + proposedWord + "!");
                    } else if (foundList.contains(proposedWord)) {
                        IO.println("  You already found " + proposedWord + ".");
                    } else {
                        IO.println("  Sorry, " + proposedWord + " is not a word you need to find.");
                    }
                    proposedWord = "";
                }
            } else if (L1 > L2) {
                if (N2 > N1) { // diagonal word bottom left to top right
                    for (int i = L1; i > L2 - 1; i--) {
                        proposedWord = proposedWord + basicGrid[i - 65][N1 - i + L1 - 48];
                    }
                    if (wordList.contains(proposedWord)) {  
                        foundList.add(proposedWord);
                        wordList.remove(proposedWord);
                        IO.println("  You found " + proposedWord + "!");
                    } else if (foundList.contains(proposedWord)) {
                        IO.println("  You already found " + proposedWord + ".");
                    } else {
                        IO.println("  Sorry, " + proposedWord + " is not a word you need to find.");
                    }
                    proposedWord = "";
                } else {  // diagonal word bottom right to top left
                    for (int i = L1; i > L2 - 1; i--) {
                        proposedWord = proposedWord + basicGrid[i - 65][N1 + i - L1 - 48];
                    }
                    if (wordList.contains(proposedWord)) {  
                        foundList.add(proposedWord);
                        wordList.remove(proposedWord);
                        IO.println("  You found " + proposedWord + "!");
                    } else if (foundList.contains(proposedWord)) {
                        IO.println("  You already found " + proposedWord + ".");
                    } else {
                        IO.println("  Sorry, " + proposedWord + " is not a word you need to find.");
                    }
                    proposedWord = "";
                }
            }

        }
        long endTime = System.nanoTime();
        double elapsedSeconds = (endTime - startTime) / 1_000_000_000.0;
        int minutes = (int) elapsedSeconds / 60;
        int seconds = (int) elapsedSeconds % 60;
        IO.println();
        IO.println("Congratulations! You completed the word search.");
        IO.println();
        System.out.println("Found: " + String.join(", ", foundList));  // as a prize print out all the words the user found in order.
        IO.println();
        IO.print("You completed the word search in ");
        String magentaText = colorize("$0", Attribute.MAGENTA_TEXT());
        IO.println((minutes + ":" + String.format("%02d",seconds)).replaceAll(".+", magentaText));
        IO.println();
        return;  // take the user back to Main.java.
    }
}
