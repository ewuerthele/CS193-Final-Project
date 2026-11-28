import java.util.ArrayList;
public class Main {
    public static void main (String[] args) {
        IO.println("Welcome to Eddie's Word Search Maker!");
        WordList wl = new WordList();
        ArrayList<String> wordList = wl.GetWordList();
        GridMaker maker = new GridMaker(wordList);
        maker.makeGrid();
        GridSolver solver = new GridSolver(maker, wordList);
        solver.SolveGrid();
        while (true) {
            boolean validChoice = false;
            while (!validChoice) {
                char answ = (IO.readln("Would you like to make another word search?\nY - Yes\nN - No\n")).toUpperCase().charAt(0);
                switch (answ){
                    case 'Y':
                        wl = new WordList();
                        wordList = wl.GetWordList();
                        maker = new GridMaker(wordList);
                        maker.makeGrid();
                        solver = new GridSolver(maker, wordList);
                        solver.SolveGrid();
                    case 'N':
                        IO.println("Thank you for playing Eddie's Word Search Maker!");
                        return;
                    default:
                        IO.println("Invalid choice. Please try again.");  
                }
            }
        }
    }
}
