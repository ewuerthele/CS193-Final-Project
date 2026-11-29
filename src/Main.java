import java.util.ArrayList;
import com.diogonunes.jcolor.Attribute;
import static com.diogonunes.jcolor.Ansi.colorize;

public class Main {
    public static void main (String[] args) {
        String cyanText = colorize("$0", Attribute.CYAN_TEXT());
        IO.println(("***************************************").replaceAll("\\*", cyanText));
        IO.print(("*").replaceAll("\\*", cyanText));
        IO.print("Welcome to Eddie's Word Search Maker!");
        IO.println(("*").replaceAll("\\*", cyanText));
        IO.println(("***************************************").replaceAll("\\*", cyanText));
        WordList wl = new WordList(); // sends the user to WordList.java
        ArrayList<String> wordList = wl.GetWordList();
        GridMaker maker = new GridMaker(wordList);  // creates the grid on the backend in GridMaker.java
        maker.makeGrid();
        GridSolver solver = new GridSolver(maker, wordList); // sends the user to GridSolver.java
        solver.SolveGrid();
        while (true) { // Do-while loops confuse me, so I just had a do above and a while below for whether users want to do multiple puzzles.
            boolean validChoice = false;
            while (!validChoice) { // Error testing in case they don't put Y or N.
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
