import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountCharactersInWord {
    public static void main(String[] args) {
        System.out.println("count the frequency of characters in the word.");
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        Map<Character, Long> collect = input.chars()
               .mapToObj(ch -> ((char) ch))
              //  .mapToObj(c -> Character.forDigit(c,10))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        collect.forEach((k, v) -> System.out.println(k + ": " + v));
        Map<Character, Long> collect2 = input
                .codePoints()
                .mapToObj(ch -> ((char) ch))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        Map<Character, Long> collect1 = input
                .chars()
                .mapToObj(ch -> ((char) ch))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        System.out.println(collect1);

    }
}
