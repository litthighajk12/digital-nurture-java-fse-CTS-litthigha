import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LambdaExpressions {

    public static void main(String[] args) {

        List<String> names = new ArrayList<>();

        names.add("Ravi");
        names.add("Anitha");
        names.add("Kumar");
        names.add("Deepa");

        Collections.sort(names,
                (name1, name2) -> name1.compareTo(name2));

        System.out.println("Sorted List:");

        names.forEach(System.out::println);
    }
}

