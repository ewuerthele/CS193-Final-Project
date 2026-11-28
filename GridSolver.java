import java.util.ArrayList;

public class GridSolver {
    private GridMaker grid;
    private ArrayList<String> wordList;
    private ArrayList<String> foundList;
    private String[][] basicGrid;
    private int size;
    private char L1;
    private char N1;
    private char L2;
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
        while (wordList.size() != 0) {
            grid.printGrid();
            boolean validAnswer = false;
            while (!validAnswer) {
                String coords = (IO.readln("Enter the first and last coordinates of a word.\nFor Example: A1B2\n")).toUpperCase();
                if (coords.length() == 4) {
                    L1 = Character.toUpperCase(coords.charAt(0));
                    N1 = coords.charAt(1);
                    L2 = Character.toUpperCase(coords.charAt(2));
                    N2 = coords.charAt(3);
                    if ((L1 >= 'A' && L1 < ('A' + size)) && 
                        (L2 >= 'A' && L2 < ('A' + size)) &&
                        (N1 >= 48 && N1 < size + 48) &&
                        (N2 >= 48 && N2 < size + 48)) {
                        if ((Math.abs(L1 - L2) == 0) ||
                            (Math.abs(N1 - N2) == 0) ||
                            ((Math.abs(L1 - L2)) == (Math.abs(N1 - N2)))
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
                proposedWord = String.valueOf(basicGrid[L1 - 65][N1 - 48]);
                if (wordList.contains(proposedWord)) {
                    foundList.add(proposedWord);
                    wordList.remove(proposedWord);
                    IO.println("You found " + proposedWord + "!");
                } else {
                    IO.println("  Sorry, " + proposedWord + " is not a word you need to find.");
                }
                proposedWord = "";
            } else if (L1 == L2) {
                if (N2 > N1) {  // horizontal word left to right
                    for (int i = N1; i < N2 + 1; i++) {
                        proposedWord = proposedWord + basicGrid[L1 - 65][i - 48];
                    }
                    if (wordList.contains(proposedWord)) {
                        foundList.add(proposedWord);
                        wordList.remove(proposedWord);
                        IO.println("You found " + proposedWord + "!");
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
                        IO.println("You found " + proposedWord + "!");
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
                        IO.println("You found " + proposedWord + "!");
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
                        IO.println("You found " + proposedWord + "!");
                    } else {
                        IO.println("  Sorry, " + proposedWord + " is not a word you need to find.");
                    }
                    proposedWord = "";
                }
            } else if (L2 > L1) {
                if (N2 > N1) { // diagonal word top left to bottom right
                    for (int i = L1; i < L2 + 1; i++) {
                        proposedWord = proposedWord + basicGrid[i - 65][N1 + i - L1 - 48];
                    }
                    if (wordList.contains(proposedWord)) {
                        foundList.add(proposedWord);
                        wordList.remove(proposedWord);
                        IO.println("You found " + proposedWord + "!");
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
                        IO.println("You found " + proposedWord + "!");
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
                        IO.println("You found " + proposedWord + "!");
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
                        IO.println("You found " + proposedWord + "!");
                    } else {
                        IO.println("  Sorry, " + proposedWord + " is not a word you need to find.");
                    }
                    proposedWord = "";
                }
            }

        }
        IO.println("Congratulations! You completed the word search.");
        return;
    }
}
