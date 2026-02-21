package streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class StreamCreation {
    public static void main(String[] args) {

        //creation of stream using arraylist(collection)
        ArrayList<Integer> arrayList=
                new ArrayList<>(Arrays.asList(1,2,3,4,5,6));

        arrayList.stream()
                .filter(n->n>2)
                .forEach(n->System.out.println(n));

        List<Integer> list=Arrays.asList(1,2,3,4,5,6);

           list.stream()
                .filter(n->n>2)
                .forEach(n->System.out.println(n));

        //creation of stream using arrays
        int[] numbers={1,2,3,4,5};

        Arrays.stream(numbers)
                .filter(n->n%2==0)
                .forEach(n-> System.out.println(n));

        //creation of stream using factory method
        Stream<String> stream = Stream.of("Java", "Spring", "Microservices");

        stream.forEach(System.out::println);

        //creation of stream using empty

        Stream<String> stream1 = Stream.empty();

        stream1.forEach(System.out::println);  // Nothing prints

        // creation of stream using generate
        Stream.generate(() -> "Hello")
                .limit(3)
                .forEach(System.out::println);

        //creation of stream using iterate
        Stream.iterate(1, n -> n + 2)
                .limit(5)
                .forEach(System.out::println);

        //creation of stream using optional
        Optional<String> optional=Optional.of("Ranga");
        optional.stream()
                .map(String::toLowerCase)
                .forEach(System.out::println);





    }
}
