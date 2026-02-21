package streams;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class PracticeQuestions {


    public static void main(String[] args) {

        //Find duplicate elements
        List<Integer> list1= Arrays.asList(1,2,2,3,4,4,5);

        Set<Integer> seen=new HashSet<>();

        Set<Integer> duplicates=list1.stream()
                .filter(x->!seen.add(x))
                .collect(Collectors.toSet());

        System.out.println(duplicates);


    }



}
