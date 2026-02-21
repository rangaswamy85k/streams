package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamCollectorMethods {
    public static void main(String[] args) {

        //Converts stream to List
        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);

        List<Integer> result1 = list1.stream()
                .filter(x -> x % 2 == 0)
                .collect(Collectors.toList());
        System.out.println(result1);
        System.out.println("------------");

        //Converts stream to Set (removes duplicates)
        List<Integer> list2 = Arrays.asList(1, 2, 2, 3, 4);

        Set<Integer> result2 = list2.stream()
                .collect(Collectors.toSet());

        System.out.println(result2);
        System.out.println("------------");

        //Converts stream to Map
        List<String> list3 = Arrays.asList("A", "B", "C");

        Map<String, Integer> result3 = list3.stream()
                .collect(Collectors.toMap(
                        x -> x,
                        x -> x.length()
                ));

        System.out.println(result3);
        System.out.println("------------");

        //Collectors.groupingBy()
        List<String> list4 = Arrays.asList("apple", "ant", "banana", "bat");

        Map<Character, List<String>> result4 = list4.stream()
                .collect(Collectors.groupingBy(x -> x.charAt(0)));

        System.out.println(result4);

        System.out.println("------------");

        //Collectors.partitioningBy()
        List<Integer> list5 = Arrays.asList(1,2,3,4,5);

        Map<Boolean, List<Integer>> result5 = list5.stream()
                .collect(Collectors.partitioningBy(x -> x % 2 == 0));

        System.out.println(result5);

        System.out.println("------------");

        //Collectors.counting()
        List<String> list6 = Arrays.asList("A", "B", "C");

        Long count = list6.stream()
                .collect(Collectors.counting());

        System.out.println(count);
        System.out.println("------------");

        //Collectors.summingInt()
        List<Integer> list7 = Arrays.asList(10, 20, 30);

        Integer sum = list7.stream()
                .collect(Collectors.summingInt(x -> x));

        System.out.println(sum);
        System.out.println("------------");

        //Collectors.averagingInt()
        List<Integer> list8 = Arrays.asList(10, 20, 30);

        Double avg = list8.stream()
                .collect(Collectors.averagingInt(x -> x));

        System.out.println(avg);
        System.out.println("------------");

        //Collectors.joining()

        List<String> list9 = Arrays.asList("Java", "Python", "C++");

        String result9 = list9.stream()
                .collect(Collectors.joining(", "));

        System.out.println(result9);
        System.out.println("------------");

        //Collectors.mapping()
        List<String> list10 = Arrays.asList("apple", "banana");

        List<Integer> result10 = list10.stream()
                .collect(Collectors.mapping(
                        x -> x.length(),
                        Collectors.toList()
                ));

        System.out.println(result10);












    }
}
