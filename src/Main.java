import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String[] sentences = {
                "The quick brown fox jumps over the lazy dog.",
                "Practice makes progress, not perfection.",
                "A journey of a thousand miles begins with a single step.",
                "Programming is the art of telling a computer what to do.",
                "Every morning the sun rises over the quiet little town.",
                "She sells seashells by the seashore on sunny afternoons.",
                "Java is a popular language used to build all kinds of software.",
                "Reading books is a great way to learn new words and ideas."
        };

        Random random = new Random();
        int index = random.nextInt(sentences.length);
        String sentence = sentences[index];

        Scanner scanner = new Scanner(System.in);
        do {
        System.out.println("Press Enter to start");
        scanner.nextLine();

        System.out.println(sentence);
        long startTime = System.nanoTime();
        String typed = scanner.nextLine();
        long endTime = System.nanoTime();

        double seconds = (endTime - startTime) / 1_000_000_000.0;
        double minutes = seconds / 60;

        int[][] mistakes = new int[sentence.length() + 1][typed.length() + 1];
        for (int i = 0; i <= sentence.length(); i++) {
            for (int j = 0; j <= typed.length(); j++) {
                if (i == 0) {
                    mistakes[i][j] = j;
                } else if (j == 0) {
                    mistakes[i][j] = i;
                } else if (sentence.charAt(i - 1) == typed.charAt(j - 1)) {
                    mistakes[i][j] = mistakes[i - 1][j - 1];
                } else {
                    int missedOrExtra = Math.min(mistakes[i - 1][j], mistakes[i][j - 1]);
                    mistakes[i][j] = 1 + Math.min(mistakes[i - 1][j - 1], missedOrExtra);
                }
            }
        }
        int longer = Math.max(sentence.length(), typed.length());
        int wrong = mistakes[sentence.length()][typed.length()];
        double accuracy = (double) (longer - wrong) / longer * 100;

        // only correct letters count, and mostly wrong typing gets 0
        double wpm = ((longer - wrong) / 5.0) / minutes;
        if (accuracy < 50) {
            wpm = 0;
        }

        System.out.printf("Time: %.1f seconds%n", seconds);
        System.out.printf("Accuracy: %.1f%%%n", accuracy);
        System.out.printf("Speed: %.1f WPM%n", wpm);

        System.out.print("Play again? (yes/no): ");
        sentence = sentences[random.nextInt(sentences.length)];
        } while (scanner.nextLine().equalsIgnoreCase("yes"));
    }
}
