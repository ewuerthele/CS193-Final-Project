import java.util.ArrayList;
public class WordList {
        public ArrayList<String> GetWordList() {
            boolean validOption = false;
            ArrayList<String> wordList = new ArrayList<>(); // Used an ArrayList because 1. custom lists can be any size, 2. the list shrinks as words are found.
            while (!validOption) {
                char answer = (IO.readln("Would you like to use a preset list or make your own?\n 1 - Countries\n 2 - Shapes\n c - Create your own\n")).charAt(0);
                switch (answer) { // Created a couple preset options in case users are too lazy to make their own (and quicker for testing)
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
                        validOption = true;
                        return wordList;
                    case 'c': // The case where users make their own lists
                        String words = null;
                        while (words == null || words.equals("")) {
                            words = (IO.readln("Please enter all words with a space in between:\n")).toUpperCase();
                            if (words == null || words.equals("")) { // If users enter nothing it totally breaks the system so this prevents it.
                                IO.println("  You must enter at least one word.");
                            }
                        }
                        String[] wordy = words.split(" "); // Me learning how to make ArrayLists :D
                        for (int i = 0; i < wordy.length; i++) {
                            wordList.add(wordy[i]);
                        }
                        validOption = true;
                        return wordList;
                    default: // Another error test where users don't input 1 2 or C.
                        IO.println("Invalid choice. Please try again.");
                }
            }
            return null;
        }
}
