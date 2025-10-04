import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamCreation {
    public static void main(String[] args) throws IOException {
        System.out.println("create stream from list collections");
        List<String> strings = List.of("one", "two", "three");
        Stream<String> sequentialStream = strings.stream();
        Stream<String> parallelStream = strings.parallelStream();
        sequentialStream.forEach(System.out::println);
        parallelStream.forEach(System.out::println);
        System.out.println("create stream from array of strings");
        Stream<String> arrayOfStream = Arrays.stream(new String[]{"one", "two", "three"});
        arrayOfStream.forEach(System.out::println);
        System.out.println("create stream static factory method");
        Stream<String> staticStream = Stream.of("one", "two", "three");
        staticStream.forEach(System.out::println);
        System.out.println("create stream for Stream.Builder()");
        Stream<String> builder = Stream.<String>builder()
                                                .add("one")
                                                .add("two")
                                                .add("three")
                                                .build();
        builder.forEach(System.out::println);
        final int[] counter = {0};
        System.out.println("create stream from primitive types");
        IntStream intStream1 = IntStream.of(1, 2, 3,4,5,6,7,8,9,10);
        IntStream intStream2 = IntStream.range(0,10);
        IntStream intStream3 = IntStream.rangeClosed(1,10);
        IntStream intStream4 = IntStream.generate(() -> counter[0]++).limit(10);
        IntStream intStream5 = IntStream.iterate(1, i -> i * 4).limit(10);
        intStream1.forEach(System.out::println);
        intStream2.forEach(System.out::println);
        intStream3.forEach(System.out::println);
        intStream4.forEach(System.out::println);
        intStream5.forEach(System.out::println);
        System.out.println("create stream from file : data.txt");
        Stream<String> fileStream = Files.lines(Paths.get("./src/resource/data.txt"));
        fileStream.forEach(System.out::println);
        System.out.println("create stream from file : data.txt by scanner");
        Stream<String> fileStream2 = new Scanner(Paths.get("./src/resource/data.txt")).tokens();
        fileStream2.forEach(System.out::println);
    }
}
