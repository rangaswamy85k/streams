package streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


public class TerminalOperation {
    public static void main(String[] args) {

        List<Integer> list= Arrays.asList(1,2,3,4,5,6,7);

        //forEach
        list.stream()
                .forEach(System.out::println);
        System.out.println("------------");

        //collect
        List<Integer> result =list.stream()
                        .filter(n->n>2)
                                .collect(Collectors.toList());//we convert to set,map also
        System.out.println(result);

        System.out.println("------------");

        //count
        long count=list.stream()
                .filter(n->n>2)
                .count();

        System.out.println(count);

        System.out.println("------------");

        //reduce
        int sum=list.stream()
                .reduce(0,(a,b)->a+b);
        System.out.println(sum);

        System.out.println("------------");

        //min
        Optional<Integer> min=list.stream()
                .min((a,b)->a.compareTo(b));
        System.out.println(min.get());

        System.out.println("------------");

        //max
        Optional<Integer> max=list.stream()
                .max((a,b)->a.compareTo(b));
        System.out.println(max.get());

        System.out.println("------------");

        //findFirst
        Optional<Integer> res=list.stream()
                .filter(n->n>2)
                .findFirst();
        System.out.println(res.get());
        System.out.println("------------");

        //findAny--In sequential stream, it usually returns the first element.
        //In parallel stream, it may return any element (not guaranteed first).
        Optional<Integer> res1=list.stream()
                .findAny();
        System.out.println(res1.get());
        System.out.println("------------");

        //anyMatch
        boolean anyMatch=list.stream()
                .anyMatch(n->n>4);
        System.out.println(anyMatch);
        System.out.println("------------");

        //allMatch
        boolean allMatch=list.stream()
                .allMatch(n->n>0);
        System.out.println(allMatch);
        System.out.println("------------");

        //noneMatch
        boolean noneMatch=list.stream()
                .noneMatch(n->n<0);
        System.out.println(noneMatch);




    }
}
