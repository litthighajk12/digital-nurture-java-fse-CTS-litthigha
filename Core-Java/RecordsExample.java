import java.util.List;

record Person(String name, int age) { }

public class RecordsExample {

    public static void main(String[] args) {

        Person person1 = new Person("Arun", 22);
        Person person2 = new Person("Priya", 17);
        Person person3 = new Person("Karthik", 25);

        System.out.println(person1);
        System.out.println(person2);
        System.out.println(person3);

        List<Person> people =
                List.of(person1, person2, person3);

        people.stream()
              .filter(person -> person.age() >= 18)
              .forEach(System.out::println);
    }
}