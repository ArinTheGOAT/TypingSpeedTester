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

        int shorter = Math.min(sentence.length(), typed.length());
        int longer = Math.max(sentence.length(), typed.length());
        int correct = 0;
        for (int i = 0; i < shorter; i++) {
            if (sentence.charAt(i) == typed.charAt(i)) {
                correct++;
            }
        }
        double accuracy = (double) correct / longer * 100;

        String[] sentenceWords = sentence.split(" ");
        String[] typedWords = typed.trim().split(" +");
        int correctWords = 0;
        for (int i = 0; i < Math.min(sentenceWords.length, typedWords.length); i++) {
            if (sentenceWords[i].equals(typedWords[i])) {
                correctWords++;
            }
        }
        accuracy = (double) correctWords / Math.max(sentenceWords.length, typedWords.length) * 100;

        double wpm = (typed.length() / 5.0) / minutes;

        System.out.printf("Time: %.1f seconds%n", seconds);
        System.out.printf("Accuracy: %.1f%%%n", accuracy);
        System.out.printf("Speed: %.1f WPM%n", wpm);

        System.out.print("Play again? (yes/no): ");
        sentence = sentences[random.nextInt(sentences.length)];
        } while (scanner.nextLine().equalsIgnoreCase("yes"));
    }
}
