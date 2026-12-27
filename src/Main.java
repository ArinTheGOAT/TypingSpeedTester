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
        System.out.println("Press Enter to start");
        scanner.nextLine();

        System.out.println(sentence);
        long startTime = System.nanoTime();
        String typed = scanner.nextLine();
        long endTime = System.nanoTime();

        double seconds = (endTime - startTime) / 1_000_000_000.0;
        double minutes = seconds / 60;
    }
}
