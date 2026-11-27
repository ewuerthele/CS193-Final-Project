import java.util.ArrayList;
public class WordList {
        public ArrayList<String> GetWordList() {
            boolean validOption = false;
            ArrayList<String> wordList = new ArrayList<>();
            while (!validOption) {
                char answer = (IO.readln("Would you like to use a preset list or make your own?\n 1 - Countries\n 2 - Shapes\n c - Create your own\n")).charAt(0);
                switch (answer) {
                    case '1':
                        wordList.add("JAPAN");
                        wordList.add("FRANCE");
                        wordList.add("BRAZIL");
                        wordList.add("CANADA");
                        wordList.add("EGYPT");
                        validOption = true;
                        return wordList;
                    case '2':
                        wordList.add("CIRCLE");
                        wordList.add("SQUARE");
                        wordList.add("OVAL");
                        wordList.add("TRIANGLE");
                        wordList.add("STAR");
                        validOption = true;validOption = true;
                        return wordList;
                    case 'c':
                        String words = (IO.readln("Please enter all words with a space in between:\n")).toUpperCase();
                        String[] wordy = words.split(" ");
                        for (int i = 0; i < wordy.length; i++) {
                            wordList.add(wordy[i]);
                        }
                        validOption = true;
                        return wordList;
                    default:
                        IO.println("Invalid choice. Please try again.");
                }
            }
            return null;
        }
}
