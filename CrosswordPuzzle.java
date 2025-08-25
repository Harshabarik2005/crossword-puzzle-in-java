import java.util.*;

public class CrosswordPuzzle {
    private char[][] grid;
    private List<Word> words;
    private List<Clue> clues;
    private Scoreboard scoreboard;
    private Scanner scanner;

    public CrosswordPuzzle() {
        grid = new char[10][10];
        for (int i = 0; i < 10; i++) {
            Arrays.fill(grid[i], '-');
        }
        words = new ArrayList<>();
        clues = new ArrayList<>();
        scoreboard = new Scoreboard();
        scanner = new Scanner(System.in);
        generatePuzzle();
    }

    private void generatePuzzle() {
        words.add(new Word("JAVA", "Programming language", 0, 0, true));
        words.add(new Word("CODE", "What programmers write", 2, 0, true));
        words.add(new Word("BUG", "Programming error", 4, 0, true));
        words.add(new Word("DATA", "Information", 6, 0, true));

        int clueNumber = 1;
        for (Word word : words) {
            placeWord(word);
            clues.add(new Clue(word.hint, clueNumber++, word.isAcross));
        }
    }

    private void placeWord(Word word) {
        int r = word.row;
        int c = word.col;
        for (int i = 0; i < word.word.length(); i++) {
            grid[r][c] = word.word.charAt(i);
            if (word.isAcross) c++;
            else r++;
        }
    }

    private void displayGrid() {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }

    private void displayClues() {
        System.out.println("\nClues:");
        for (Clue clue : clues) {
            System.out.println(clue.number + ". " + clue.clue + (clue.isAcross ? " (Across)" : " (Down)"));
        }
    }

    private void playGame() {
        System.out.println("Welcome to the Crossword Puzzle!\n");
        displayClues();
        while (true) {
            System.out.print("\nEnter clue number to answer (or 0 for hint, -1 to quit): ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == -1) {
                break;
            } else if (choice == 0) {
                giveHint();
                continue;
            }

            if (choice > 0 && choice <= words.size()) {
                Word word = words.get(choice - 1);
                System.out.print("Enter your answer: ");
                String answer = scanner.nextLine().toUpperCase();

                if (answer.equals(word.word)) {
                    System.out.println("Correct!");
                    scoreboard.incrementScore();
                } else {
                    System.out.println("Incorrect!");
                    scoreboard.deductScore();
                }
                System.out.println("Current Score: " + scoreboard.getScore());
            }
        }
    }

    private void giveHint() {
        Random rand = new Random();
        Word word = words.get(rand.nextInt(words.size()));
        System.out.println("Hint: The word at clue contains " + word.word.length() + " letters.");
        scoreboard.deductScore();
    }

    public static void main(String[] args) {
        CrosswordPuzzle puzzle = new CrosswordPuzzle();
        puzzle.displayGrid();
        puzzle.playGame();
    }
}