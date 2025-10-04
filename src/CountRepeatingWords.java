import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountRepeatingWords {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String words = scanner.nextLine();
        List<String> list = Arrays.asList(words.split("\\s+"));
        LinkedHashMap<String, Long> collect = list
                .stream()
                .filter(Objects::nonNull)
                .map(String::trim)
                .map(word -> word.toLowerCase(Locale.ROOT).replaceAll("[^a-zA-Z]", ""))
                .filter(word -> !word.isEmpty())
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        System.out.println(collect);
    }
}
