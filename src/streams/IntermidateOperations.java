package streams;


import java.util.Arrays;
import java.util.List;



public class IntermidateOperations {

    public static void main(String[] args) {

        List<Integer> list= Arrays.asList(1,2,3,4,5,6,2,3);

        //filter
        list.stream()
                .filter(n->n%2==0)
                .forEach(System.out::println);

        System.out.println("------------");

        //map
        list.stream()
                .map(n->n*n)
                .forEach(System.out::println);

        System.out.println("------------");

        //flatmap
        List<List<Integer>> numbers=Arrays.asList(
                Arrays.asList(1,2),
                Arrays.asList(3,4)
        );

        numbers.stream()
                .flatMap(l->l.stream())
                .forEach(System.out::println);
        System.out.println("------------");

        //distinct
        list.stream()
                .distinct()
                .forEach(System.out::println);
        System.out.println("------------");

        //sorted
        Arrays.asList(1,5,3,4,2)
                .stream()
                .sorted()
                .forEach(System.out::println);

        System.out.println("------------");

        //peek
        list.stream()
                .peek(x->System.out.println("Before: "+x))
                .map(x->x*2)
                .forEach(System.out::println);
        System.out.println("------------");

        //limit
        list.stream()
                .limit(3)
                .forEach(System.out::println);
        System.out.println("------------");

        //skip
        list.stream()
                .skip(2)
                .forEach(System.out::println);



    }
}
