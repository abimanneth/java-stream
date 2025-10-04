import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.Scanner;

public class TopLongestWord {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        String[] words = input.split("\\s+");

        String longestWord = Arrays.stream(words)
                .filter(Objects::nonNull)
                .map(String::toLowerCase)
                .map(String::trim)
                .filter(word -> !word.isEmpty()).min(Comparator.comparingInt(String::length).reversed().thenComparing(Comparator.naturalOrder()))
                .orElse(null);
        System.out.println(longestWord);

    }
}
