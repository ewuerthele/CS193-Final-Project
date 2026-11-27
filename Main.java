import java.util.ArrayList;
public class Main {
    public static void main (String[] args) {
        WordList wl = new WordList();
        ArrayList<String> wordList = wl.GetWordList();
        GridMaker maker = new GridMaker(wordList);
        maker.makeGrid();
        wordList = maker.updateList();
        maker.printGrid();
    }
}
